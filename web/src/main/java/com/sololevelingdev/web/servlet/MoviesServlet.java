package com.sololevelingdev.web.servlet;

import com.sololevelingdev.web.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;

import static com.sololevelingdev.web.util.UrlPath.MOVIES;

@WebServlet(MOVIES)
public class MoviesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("currentYear", LocalDate.now().getYear());
        req.getRequestDispatcher(JspHelper.getPath("movies")).forward(req, resp);
    }
}
