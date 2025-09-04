package com.sololevelingdev.web.servlet;

import com.sololevelingdev.service.dto.CreateUserDto;
import com.sololevelingdev.service.exception.ValidationException;
import com.sololevelingdev.service.service.UserService;
import com.sololevelingdev.web.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import static com.sololevelingdev.web.util.UrlPath.LOGIN;
import static com.sololevelingdev.web.util.UrlPath.REGISTRATION;

@WebServlet(REGISTRATION)
public class RegistrationServlet extends HttpServlet {

    private final UserService userService = UserService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(JspHelper.getPath("registration")).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        var userDto = CreateUserDto.builder()
                .firstName(req.getParameter("firstName"))
                .lastName(req.getParameter("lastName"))
                .email(req.getParameter("email"))
                .createPassword(req.getParameter("createPassword"))
                .confirmPassword(req.getParameter("confirmPassword"))
                .build();

        try {
            userService.create(userDto);
            resp.sendRedirect(LOGIN + "?email=" + req.getParameter("email"));
        } catch (ValidationException exception) {
            req.setAttribute("errors", exception.getErrors());
            doGet(req, resp);
        }
    }
}
