package org.example.entity.club.view;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.entity.club.Club;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Named
@RequestScoped
public class ClubList implements Serializable {

    private ClubService clubService;

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    public List<Club> getClubs() {
        return clubService.getClubs();
    }

    public String deleteAction(Club club) {
        clubService.deleteClub(club);
        return "club_list.xhtml?faces-redirect=true";
    }

}
