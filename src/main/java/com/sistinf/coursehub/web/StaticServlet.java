package com.sistinf.coursehub.web;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;

public class StaticServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String path = req.getRequestURI();
        if (path == null || path.equals("/") || path.isBlank()) {
            serve(resp, "static/index.html", "text/html; charset=UTF-8");
            return;
        }

        if (path.equals("/app.js")) {
            serve(resp, "static/app.js", "application/javascript; charset=UTF-8");
            return;
        }
        if (path.equals("/style.css")) {
            serve(resp, "static/style.css", "text/css; charset=UTF-8");
            return;
        }

        resp.setStatus(404);
        resp.setContentType("text/plain; charset=UTF-8");
        resp.getWriter().write("Not Found");
    }

    private void serve(HttpServletResponse resp, String classpathResource, String contentType) throws IOException {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(classpathResource)) {
            if (in == null) {
                resp.setStatus(404);
                resp.setContentType("text/plain; charset=UTF-8");
                resp.getWriter().write("Resource not found");
                return;
            }
            resp.setStatus(200);
            resp.setContentType(contentType);
            byte[] bytes = in.readAllBytes();
            resp.getOutputStream().write(bytes);
        }
    }
}
