package org.example.entity.club.view;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.entity.club.Club;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;

import java.io.Serializable;
import java.util.Set;

@Named
@RequestScoped
public class ClubList implements Serializable {

    @Inject
    private ClubService clubService;

    public Set<Club> getClubs() {
        return clubService.getClubs();
    }

    public String deleteAction(Club club) {
        clubService.deleteClub(club);
        return "club_list.xhtml?faces-redirect=true";
    }

}
