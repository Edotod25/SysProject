package com.sistinf.coursehub.web;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class StaticServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        /*
         * TODO Step-by-step
         * 1) Servire / come static/index.html.
         * 2) Servire /app.js e /style.css.
         * 3) Gestire 404 per risorse mancanti.
         */
        throw new UnsupportedOperationException("TODO: implementare StaticServlet");
    }
}
