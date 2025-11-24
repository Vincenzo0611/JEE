package org.example.controller;


import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.FootballerMapper;
import org.example.entity.footballer.dto.FootballerDto;
import org.example.entity.footballer.service.FootballerService;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Path("club/{clubId}/footballer")
public class FootballerController {
    FootballerService footballerService;

    @EJB
    void setFootballerService(FootballerService footballerService) {
        this.footballerService = footballerService;
    }

    ClubService clubService;

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @POST
    public Response create(@PathParam("clubId") UUID clubId, Footballer footballer, @Context UriInfo uriInfo) {
        if(clubService.getClubById(clubId) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        footballer.setClub(clubService.getClubById(clubId));
        footballerService.createFootballer(footballer);
        return Response.ok().build();
    }

    @GET
    public Response getAll(@PathParam("clubId") UUID clubId) {
        if (clubService.getClubById(clubId) == null) return Response.status(Response.Status.NOT_FOUND).build();
        var footballer = footballerService.getFootballers(clubId);
        List<FootballerDto> dtoList = FootballerMapper.toDtoList(footballer);
        return Response.ok(dtoList).build();
    }

    @GET
    @Path("{footballerId}")
    public Response getOne(@PathParam("clubId") UUID clubId, @PathParam("footballerId") UUID footballerId) {
        Footballer f = footballerService.getFootballerById(footballerId);
        if (f == null || !Objects.equals(f.getClub().getId(), clubId))
            return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(FootballerMapper.toDto(f)).build();
    }


    @PUT
    @Path("{footballerId}")
    public Response update(@PathParam("clubId") UUID clubId, @PathParam("footballerId") UUID footballerId, Footballer footballer) {
        if(footballer == null) return Response.status(Response.Status.BAD_REQUEST).build();
        if(footballerService.getFootballerById(footballerId) == null)
            return Response.status(Response.Status.NOT_FOUND).build();
        if(clubService.getClubById(clubId) == null)
            return Response.status(Response.Status.BAD_REQUEST).build();
        footballer.setClub(clubService.getClubById(clubId));
        footballer.setId(footballerId);
        footballerService.updateFootballer(footballer);
        return Response.ok().build();

    }

    @DELETE
    @Path("{footballerId}")
    public Response delete(@PathParam("clubId") UUID clubId, @PathParam("footballerId") UUID footballerId) {
        Footballer f = footballerService.getFootballerById(footballerId);
        if (!Objects.equals(f.getClub().getId(), clubId))
            return Response.status(Response.Status.NOT_FOUND).build();
        footballerService.deleteFootballer(f);
        return Response.noContent().build();
    }
}
