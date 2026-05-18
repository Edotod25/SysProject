package com.sistinf.coursehub;

import com.sistinf.coursehub.db.Database;
import com.sistinf.coursehub.model.EnrollmentStatus;
import com.sistinf.coursehub.repository.CourseRepository;
import com.sistinf.coursehub.repository.EnrollmentRepository;
import com.sistinf.coursehub.repository.StudentRepository;
import com.sistinf.coursehub.service.CourseService;
import com.sistinf.coursehub.service.EnrollmentService;
import com.sistinf.coursehub.service.StudentService;

import javax.sql.DataSource;

public class CourseHubApplication {
    public static void main(String[] args) {
        /*
         * TODO Step-by-step
         * 1) Creare DataSource H2 in-memory (classe Database).
         * 2) Eseguire script schema.sql e data.sql.
         * 3) Istanziare repository JDBC.
         * 4) Istanziare service layer con regole business.
         * 5) Istanziare controller.
         * 6) Configurare Jetty embedded e mappare ApiServlet su /api/*.
         * 7) Configurare StaticServlet su /* per frontend.
         * 8) Avviare server su porta 8080.
         */

        // 1) Creare DataSource H2 in-memory (classe Database).
        // 2) Eseguire script schema.sql e data.sql.

        DataSource dataSource = Database.createDataSource();
        Database.initialize(dataSource);

        // 3) Istanziare repository JDBC.

        StudentRepository studentRepository = new StudentRepository(dataSource);
        CourseRepository courseRepository = new CourseRepository(dataSource);
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository(dataSource);

        // 4) Istanziare service layer con regole business.

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository, studentService, courseService);



        throw new UnsupportedOperationException("TODO: implementare bootstrap applicazione");
    }
}
