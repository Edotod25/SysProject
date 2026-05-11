package com.sistinf.coursehub.web;

import com.sistinf.coursehub.controller.CourseController;
import com.sistinf.coursehub.controller.DashboardController;
import com.sistinf.coursehub.controller.EnrollmentController;
import com.sistinf.coursehub.controller.StudentController;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ApiServlet extends HttpServlet {

    /*
         * TODO Step-by-step
         * 1) Preparare regex path variables.
         * 2) Aggiungere controllers
         */

    public ApiServlet(
            StudentController studentController,
            CourseController courseController,
            EnrollmentController enrollmentController,
            DashboardController dashboardController
    ) {
        /*
         * TODO Costruttore
         */
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        /*
         * TODO Step-by-step
         * 1) Effettuare dispatch per method + path.
         * 2) Supportare endpoint students/courses/enrollments/dashboard.
         * 3) Leggere JSON request body per POST.
         * 4) Scrivere JSON response con status corretti (200/201).
         * 5) Gestire eccezioni con GlobalExceptionHandler.
         */
        throw new UnsupportedOperationException("TODO: implementare ApiServlet");
    }
}
