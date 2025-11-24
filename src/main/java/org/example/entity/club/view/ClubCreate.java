package org.example.entity.club.view;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import org.example.entity.League;
import org.example.entity.club.Club;
import org.example.entity.club.service.ClubService;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Named
@RequestScoped
public class ClubCreate {
    private ClubService clubService;


    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @Getter
    @Setter
    private Club club = Club.builder()
            .id(UUID.randomUUID())
            .name("")
            .league(null)
            .build();

    public List<League> getLeagues() {
        return Arrays.asList(League.values());
    }

    public String save() {
        clubService.createClub(club);
        return "club_list.xhtml?faces-redirect=true";
    }
}
