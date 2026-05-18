package com.sistinf.coursehub.web;

import com.sistinf.coursehub.controller.CourseController;
import com.sistinf.coursehub.controller.DashboardController;
import com.sistinf.coursehub.controller.EnrollmentController;
import com.sistinf.coursehub.controller.StudentController;
import com.sistinf.coursehub.dto.CourseRequest;
import com.sistinf.coursehub.dto.EnrollmentRequest;
import com.sistinf.coursehub.dto.StudentRequest;
import com.sistinf.coursehub.exception.ApiException;
import com.sistinf.coursehub.exception.GlobalExceptionHandler;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ApiServlet extends HttpServlet {
    private static final Pattern STUDENT_ID = Pattern.compile("^/students/(\\d+)$");
    private static final Pattern STUDENT_DISABLE = Pattern.compile("^/students/(\\d+)/disable$");
    private static final Pattern COURSE_ID = Pattern.compile("^/courses/(\\d+)$");
    private static final Pattern ENROLLMENT_CANCEL = Pattern.compile("^/enrollments/(\\d+)/cancel$");
    private static final Pattern ENROLLMENT_BY_STUDENT = Pattern.compile("^/enrollments/student/(\\d+)$");
    private static final Pattern ENROLLMENT_BY_COURSE = Pattern.compile("^/enrollments/course/(\\d+)$");

    private final StudentController studentController;
    private final CourseController courseController;
    private final EnrollmentController enrollmentController;
    private final DashboardController dashboardController;

    public ApiServlet(
            StudentController studentController,
            CourseController courseController,
            EnrollmentController enrollmentController,
            DashboardController dashboardController
    ) {
        this.studentController = studentController;
        this.courseController = courseController;
        this.enrollmentController = enrollmentController;
        this.dashboardController = dashboardController;
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            dispatch(req, resp);
        } catch (Throwable t) {
            GlobalExceptionHandler.ErrorResponse error = GlobalExceptionHandler.toErrorResponse(t);
            writeJson(resp, error.httpStatus(), error.body());
        }
    }

    private void dispatch(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String method = req.getMethod();
        String path = req.getPathInfo();
        if (path == null) path = "/";

        if ("GET".equals(method) && "/dashboard/summary".equals(path)) {
            writeJson(resp, 200, dashboardController.summary());
            return;
        }

        if ("GET".equals(method) && "/students".equals(path)) {
            writeJson(resp, 200, studentController.all());
            return;
        }
        if ("GET".equals(method) && "/students/active".equals(path)) {
            writeJson(resp, 200, studentController.active());
            return;
        }
        if ("POST".equals(method) && "/students".equals(path)) {
            StudentRequest body = Jsons.MAPPER.readValue(req.getInputStream(), StudentRequest.class);
            writeJson(resp, 201, studentController.create(body));
            return;
        }
        Matcher mStudentId = STUDENT_ID.matcher(path);
        if ("GET".equals(method) && mStudentId.matches()) {
            writeJson(resp, 200, studentController.byId(Long.parseLong(mStudentId.group(1))));
            return;
        }
        Matcher mDisable = STUDENT_DISABLE.matcher(path);
        if ("PATCH".equals(method) && mDisable.matches()) {
            writeJson(resp, 200, studentController.disable(Long.parseLong(mDisable.group(1))));
            return;
        }

        if ("GET".equals(method) && "/courses".equals(path)) {
            writeJson(resp, 200, courseController.all());
            return;
        }
        if ("GET".equals(method) && "/courses/active".equals(path)) {
            writeJson(resp, 200, courseController.active());
            return;
        }
        if ("POST".equals(method) && "/courses".equals(path)) {
            CourseRequest body = Jsons.MAPPER.readValue(req.getInputStream(), CourseRequest.class);
            writeJson(resp, 201, courseController.create(body));
            return;
        }
        Matcher mCourseId = COURSE_ID.matcher(path);
        if ("GET".equals(method) && mCourseId.matches()) {
            writeJson(resp, 200, courseController.byId(Long.parseLong(mCourseId.group(1))));
            return;
        }

        if ("GET".equals(method) && "/enrollments".equals(path)) {
            writeJson(resp, 200, enrollmentController.all());
            return;
        }
        if ("POST".equals(method) && "/enrollments".equals(path)) {
            EnrollmentRequest body = Jsons.MAPPER.readValue(req.getInputStream(), EnrollmentRequest.class);
            writeJson(resp, 201, enrollmentController.enroll(body));
            return;
        }
        Matcher mCancel = ENROLLMENT_CANCEL.matcher(path);
        if ("PATCH".equals(method) && mCancel.matches()) {
            writeJson(resp, 200, enrollmentController.cancel(Long.parseLong(mCancel.group(1))));
            return;
        }
        Matcher mByStudent = ENROLLMENT_BY_STUDENT.matcher(path);
        if ("GET".equals(method) && mByStudent.matches()) {
            writeJson(resp, 200, enrollmentController.byStudent(Long.parseLong(mByStudent.group(1))));
            return;
        }
        Matcher mByCourse = ENROLLMENT_BY_COURSE.matcher(path);
        if ("GET".equals(method) && mByCourse.matches()) {
            writeJson(resp, 200, enrollmentController.byCourse(Long.parseLong(mByCourse.group(1))));
            return;
        }

        if ("GET".equals(method) && "/reports/course-load".equals(path)) {
            int min = 0;
            String minParam = req.getParameter("min");
            if (minParam != null && !minParam.isBlank()) {
                min = Integer.parseInt(minParam);
            }
            writeJson(resp, 200, reportController.courseLoad(min));
            return;
        }
        if ("GET".equals(method) && "/reports/student-recap".equals(path)) {
            writeJson(resp, 200, reportController.studentRecap());
            return;
        }

        throw new ApiException(404, "Not Found", "Endpoint non trovato: " + method + " " + path);
    }

    private void writeJson(HttpServletResponse response, int status, Object body) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        Jsons.MAPPER.writeValue(response.getOutputStream(), body);
    }
}
