package org.example.entity.club.service;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.annotation.View;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.example.entity.club.Club;
import org.example.entity.club.repository.ClubRepository;

import java.io.Serializable;
import java.util.*;
import jakarta.security.enterprise.SecurityContext;
import org.example.entity.user.UserRoles;


@LocalBean
@Stateless
@NoArgsConstructor(force = true)
public class ClubService {
    @Inject
    private ClubRepository clubRepository;

    private final SecurityContext securityContext;

    @Inject
    public ClubService(@SuppressWarnings("CdiInjectionPointsInspection") SecurityContext securityContext) {
        this.securityContext = securityContext;
    }

    @RolesAllowed(UserRoles.USER)
    public List<Club> getClubs() {
        return clubRepository.getClubs();
    }

    @RolesAllowed(UserRoles.USER)
    public Club getClubByName(String name)
    {
        Optional<Club> club = clubRepository.getClubByName(name);
        return club.orElse(null);
    }

    @RolesAllowed(UserRoles.USER)
    public Club getClubById(UUID id) {
        Optional<Club> club = clubRepository.getClubById(id);
        return club.orElse(null);
    }

    @RolesAllowed(UserRoles.ADMIN)
    public void addClub(Club club) {
        clubRepository.addClub(club);
    }

    @RolesAllowed(UserRoles.ADMIN)
    public void deleteClub(Club club) {

        clubRepository.removeClub(club);
    }

    @RolesAllowed(UserRoles.ADMIN)
    public void createClub(Club club) {
        clubRepository.addClub(club);
    }

    @RolesAllowed(UserRoles.ADMIN)
    public Club updateClub(UUID id, Club club) {
        return clubRepository.updateClub(id, club);
    }

}
