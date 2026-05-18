package com.sistinf.coursehub;

import com.sistinf.coursehub.controller.CourseController;
import com.sistinf.coursehub.controller.DashboardController;
import com.sistinf.coursehub.controller.EnrollmentController;
import com.sistinf.coursehub.controller.StudentController;
import com.sistinf.coursehub.db.Database;
import com.sistinf.coursehub.repository.CourseRepository;
import com.sistinf.coursehub.repository.EnrollmentRepository;
import com.sistinf.coursehub.repository.StudentRepository;
import com.sistinf.coursehub.service.CourseService;
import com.sistinf.coursehub.service.EnrollmentService;
import com.sistinf.coursehub.service.StudentService;
import com.sistinf.coursehub.web.ApiServlet;
import com.sistinf.coursehub.web.StaticServlet;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

import javax.sql.DataSource;

public class CourseHubApplication {
    public static void main(String[] args) throws Exception {
        DataSource dataSource = Database.createDataSource();
        Database.initialize(dataSource);

        StudentRepository studentRepository = new StudentRepository(dataSource);
        CourseRepository courseRepository = new CourseRepository(dataSource);
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository(dataSource);

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository, studentService, courseService);
        studentService.setEnrollment(enrollmentService);

        StudentController studentController = new StudentController(studentService);
        CourseController courseController = new CourseController(courseService);
        EnrollmentController enrollmentController = new EnrollmentController(enrollmentService);
        DashboardController dashboardController = new DashboardController(studentService, courseService, enrollmentService);

        Server server = new Server(8080);
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        context.addServlet(new ServletHolder(new ApiServlet(
                studentController,
                courseController,
                enrollmentController,
                dashboardController
        )), "/api/*");
        context.addServlet(new ServletHolder(new StaticServlet()), "/*");

        server.setHandler(context);
        server.start();
        server.join();
    }
}
