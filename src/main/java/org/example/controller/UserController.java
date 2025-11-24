package org.example.controller;


import jakarta.ejb.EJB;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.service.FootballerService;
import org.example.entity.user.User;
import org.example.entity.user.service.UserService;

import java.util.UUID;

@Path("user")
public class UserController {

    UserService userService;

    @EJB
    void setFootballerService(UserService userService) {
        this.userService = userService;
    }

    @POST
    public Response registerUser(User user) {
        userService.create(user);
        return  Response.status(Response.Status.CREATED).build();
    }
}
