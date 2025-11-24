package org.example.entity.footballer.view;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import org.example.entity.club.Club;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.service.FootballerService;

import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@ViewScoped
@Named
public class FootballerList implements Serializable {

    private FootballerService footballerService;

    @EJB
    void setFootballerService(FootballerService footballerService) {
        this.footballerService = footballerService;
    }

    private ClubService clubService;

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @Setter
    @Getter
    private UUID id;

    public List<Footballer> getFootballers()
    {
        return footballerService.getFootballers(id);
    }

    public Club getClub()
    {
        return clubService.getClubById(id);
    }

    public String deleteAction(Footballer footballer) {
        footballerService.deleteFootballer(footballer);
        return "/club/club_list.xhtml?faces-redirect=true";
    }

}
