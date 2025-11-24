package org.example.controller;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.entity.user.User;
import org.example.entity.user.dto.UserMapper;
import org.example.entity.user.service.UserService;

import java.io.IOException;
import java.util.UUID;

@WebServlet(urlPatterns = "/user")
public class UserServlet extends HttpServlet {

    private UserService userService;
    private final Jsonb jsonb = JsonbBuilder.create();

    @EJB
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        String uuid = request.getParameter("id");
        if(uuid == null) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(jsonb.toJson(UserMapper.toUsersGet(userService.getAll())));
            return;
        }
        else {
            User u = userService.getById(UUID.fromString(uuid));
            if(u == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            response.getWriter().write(jsonb.toJson(UserMapper.toUserGet(u)));
            return;
        }
    }
}
