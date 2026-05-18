const el = {
  summaryCards: document.getElementById('summaryCards'),
  studentsTbody: document.getElementById('studentsTbody'),
  coursesTbody: document.getElementById('coursesTbody'),
  enrollmentsTbody: document.getElementById('enrollmentsTbody'),
  reportOutput: document.getElementById('reportOutput'),
  logOutput: document.getElementById('logOutput'),
  errorContainer: document.getElementById('errorContainer')
};
const darkModeToggle = document.getElementById('darkModeToggle');

function initDarkMode() {
  const isDarkMode = localStorage.getItem('darkMode') === 'true';
  if (isDarkMode) {
    document.body.classList.add('dark-mode');
    darkModeToggle.checked = true;
  } else {
    document.body.classList.remove('dark-mode');
    darkModeToggle.checked = false;
  }
}

darkModeToggle.addEventListener('change', () => {
  if (darkModeToggle.checked) {
    document.body.classList.add('dark-mode');
    localStorage.setItem('darkMode', 'true');
  } else {
    document.body.classList.remove('dark-mode');
    localStorage.setItem('darkMode', 'false');
  }
});

initDarkMode();

function log(message, payload) {
  const line = `[${new Date().toLocaleTimeString()}] ${message}`;
  el.logOutput.textContent = `${line}${payload ? '\n' + JSON.stringify(payload, null, 2) : ''}\n\n${el.logOutput.textContent}`;
}

async function api(path, options) {
  const response = await fetch(path, options);
  let body = null;
  try {
    body = await response.json();
  } catch (_) {
    body = null;
  }

  if (!response.ok) {
    throw new Error(body?.message || `HTTP ${response.status}`);
  }

  return body;
}

function renderSummary(summary) {
  const entries = [
    ['Studenti totali', summary.totalStudents],
    ['Studenti attivi', summary.activeStudents],
    ['Corsi totali', summary.totalCourses],
    ['Corsi attivi', summary.activeCourses],
    ['Iscrizioni totali', summary.totalEnrollments],
    ['Iscrizioni attive', summary.activeEnrollments]
  ];

  el.summaryCards.innerHTML = entries.map(([label, value]) => `
    <article class="kpi">
      <span class="label">${label}</span>
      <span class="value">${value}</span>
    </article>
  `).join('');
}

function renderStudents(rows) {
  el.studentsTbody.innerHTML = rows.map(s => `
    <tr>
      <td>${s.id}</td>
      <td>${s.fullName}</td>
      <td>${s.email}</td>
      <td>${s.active ? 'SI' : 'NO'}</td>
      <td>${s.active ? `<button class="btn" data-disable-student="${s.id}">Disattiva</button>` : '-'}</td>
    </tr>
  `).join('');
}

function renderCourses(rows) {
  el.coursesTbody.innerHTML = rows.map(c => `
    <tr>
      <td>${c.id}</td>
      <td>${c.title}</td>
      <td>${c.category}</td>
      <td>${c.maxSeats}</td>
      <td>${c.active ? 'SI' : 'NO'}</td>
    </tr>
  `).join('');
}

function renderEnrollments(rows) {
  el.enrollmentsTbody.innerHTML = rows.map(e => `
    <tr>
      <td>${e.enrollmentId}</td>
      <td>${e.studentName} (#${e.studentId})</td>
      <td>${e.courseTitle} (#${e.courseId})</td>
      <td>${e.status}</td>
      <td>${e.enrolledAt ? e.enrolledAt.replace('T', ' ') : '-'}</td>
      <td>${e.status === 'ACTIVE' ? `<button class="btn" data-cancel-enrollment="${e.enrollmentId}">Annulla</button>` : '-'}</td>
    </tr>
  `).join('');
}

async function loadSummary() {
  const summary = await api('/api/dashboard/summary');
  renderSummary(summary);
  log('Dashboard aggiornata');
}

async function loadStudents(path = '/api/students') {
  const rows = await api(path);
  renderStudents(rows);
  log('Studenti caricati', { endpoint: path, count: rows.length });
}

async function loadCourses(path = '/api/courses') {
  const rows = await api(path);
  renderCourses(rows);
  log('Corsi caricati', { endpoint: path, count: rows.length });
}

async function loadEnrollments(path = '/api/enrollments') {
  const rows = await api(path);
  renderEnrollments(rows);
  log('Iscrizioni caricate', { endpoint: path, count: rows.length });
}

async function refreshAll() {
  try {
    await Promise.all([
      loadSummary(),
      loadStudents(),
      loadCourses(),
      loadEnrollments()
    ]);
  } catch (error) {
    log('Errore refresh', { message: error.message });
  }
}

document.getElementById('refreshAllBtn').addEventListener('click', refreshAll);

document.getElementById('studentForm').addEventListener('submit', async (event) => {
  event.preventDefault();
  const payload = {
    fullName: document.getElementById('studentName').value.trim(),
    email: document.getElementById('studentEmail').value.trim()
  };

  try {
    const body = await api('/api/students', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    log('Studente creato', body);
    event.target.reset();
    await refreshAll();
  } catch (error) {
    log('Errore creazione studente', { message: error.message });
  }
});

document.getElementById('courseForm').addEventListener('submit', async (event) => {
  event.preventDefault();
  const payload = {
    title: document.getElementById('courseTitle').value.trim(),
    category: document.getElementById('courseCategory').value.trim(),
    maxSeats: Number(document.getElementById('courseSeats').value)
  };

  try {
    const body = await api('/api/courses', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    log('Corso creato', body);
    event.target.reset();
    await refreshAll();
  } catch (error) {
    log('Errore creazione corso', { message: error.message });
  }
});

document.getElementById('enrollmentForm').addEventListener('submit', async (event) => {
  event.preventDefault();
  const payload = {
    studentId: Number(document.getElementById('studentId').value),
    courseId: Number(document.getElementById('courseId').value)
  };

  try {
    const body = await api('/api/enrollments', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    log('Iscrizione creata', body);
    event.target.reset();
    await refreshAll();
  } catch (error) {
    log('Errore iscrizione', { message: error.message });
  }
});

document.getElementById('loadStudentsBtn').addEventListener('click', () => loadStudents('/api/students'));
document.getElementById('loadActiveStudentsBtn').addEventListener('click', () => loadStudents('/api/students/active'));
document.getElementById('loadCoursesBtn').addEventListener('click', () => loadCourses('/api/courses'));
document.getElementById('loadActiveCoursesBtn').addEventListener('click', () => loadCourses('/api/courses/active'));
document.getElementById('loadEnrollmentsBtn').addEventListener('click', () => loadEnrollments('/api/enrollments'));

document.getElementById('filterByStudentBtn').addEventListener('click', () => {
  const studentId = Number(document.getElementById('filterStudentId').value);
  if (!studentId) {
    return;
  }
  loadEnrollments(`/api/enrollments/student/${studentId}`);
});

document.getElementById('filterByCourseBtn').addEventListener('click', () => {
  const courseId = Number(document.getElementById('filterCourseId').value);
  if (!courseId) {
    return;
  }
  loadEnrollments(`/api/enrollments/course/${courseId}`);
});

el.studentsTbody.addEventListener('click', async (event) => {
  const id = event.target.getAttribute('data-disable-student');
  if (!id) {
    return;
  }

  try {
    const body = await api(`/api/students/${id}/disable`, { method: 'PATCH' });
    log('Studente disattivato', body);
    await refreshAll();
  } catch (error) {
    log('Errore disattivazione studente', { message: error.message });
  }
});

el.enrollmentsTbody.addEventListener('click', async (event) => {
  const id = event.target.getAttribute('data-cancel-enrollment');
  if (!id) {
    return;
  }

  try {
    const body = await api(`/api/enrollments/${id}/cancel`, { method: 'PATCH' });
    log('Iscrizione annullata', body);
    await refreshAll();
  } catch (error) {
    log('Errore annullamento iscrizione', { message: error.message });
  }
});

// TODO da richiamare quando si verifica un'eccezione
function showError(message) {
    console.log('Dentro showError');
    console.log('Message ' + message);
    const box = document.createElement('div');
    box.className = 'error-box';
    box.innerHTML = `
        <span><strong>Errore:</strong> ${message}</span>
        <button class="close-btn">&times;</button>
    `;

    box.querySelector('.close-btn').onclick = () => box.remove();

    el.errorContainer.appendChild(box);

    setTimeout(() => {
        if (box.parentNode) box.remove();
    }, 5000);
}

refreshAll();
