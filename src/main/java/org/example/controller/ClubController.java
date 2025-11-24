package org.example.controller;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.example.entity.club.Club;
import org.example.entity.club.ClubMapper;
import org.example.entity.club.dto.ClubDto;
import org.example.entity.club.service.ClubService;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Path("/club")
public class ClubController {

    private ClubService clubService;

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @GET()
    @Produces(MediaType.APPLICATION_JSON)
    public Response getClubs()
    {
        var clubs = clubService.getClubs();
        List<ClubDto> dtoList = ClubMapper.toDtoList(clubs);
        return Response.ok(dtoList).build();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(Club c, @Context UriInfo uriInfo) {
        Club club = Club.builder().id(c.getId()).name(c.getName()).league(c.getLeague()).build();
        clubService.createClub(club);
        return Response.ok().build();
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOne(@PathParam("id") UUID id) {
        var club = clubService.getClubById(id);
        ClubDto dto = ClubMapper.toDto(club);
        return Response.ok(dto).build();
    }

    @PUT
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("id") UUID id, Club c) {
        Club updated = clubService.updateClub(id, c);
        if (updated == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") UUID id) {
        Club club = clubService.getClubById(id);
        if(club == null) return Response.status(Response.Status.NOT_FOUND).build();
        clubService.deleteClub(club);
        return Response.noContent().build();
    }
}
