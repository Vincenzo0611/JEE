package org.example.controller;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.FileManager;
import org.example.entity.user.service.UserService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.UUID;

@WebServlet(urlPatterns = "/portrait")
@MultipartConfig(maxFileSize = 200 * 1024)
public class PortraitServlet extends HttpServlet{

    private UserService userService;
    @Inject
    private FileManager fileManager;
    private final Jsonb jsonb = JsonbBuilder.create();


    @EJB
    void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("image/png");
        String uuid = request.getParameter("id");
        if(uuid == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No UUID found");
            return;
        }
        else {
            String portrait = userService.getPortrait(UUID.fromString(uuid));
            if(portrait == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            Path path = Paths.get(portrait);
            response.setContentType("image/png");
            Files.copy(path, response.getOutputStream());
            return;
        }
    }

    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uuid = request.getParameter("id");
        if(uuid == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No UUID found");
            return;
        }
        else {
            if(userService.getById(UUID.fromString(uuid)) == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No such user");
                return;
            }
            userService.putPortrait(UUID.fromString(uuid),fileManager.saveUploadedFile(request.getPart("portrait").getInputStream(), uuid.toString()).toString());
            return;
        }
    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String uuid = request.getParameter("id");
        if(uuid == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No UUID found");
            return;
        }
        else {
            if(userService.getById(UUID.fromString(uuid)) == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No such user");
                return;
            }
            userService.deletePortrait(UUID.fromString(uuid));

            return;
        }
    }

}