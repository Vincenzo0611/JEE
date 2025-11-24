package org.example.entity.footballer.view;

import jakarta.annotation.PostConstruct;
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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Named
@ViewScoped
public class FootballerEdit implements Serializable {

    private FootballerService footballerService;

    private ClubService clubService;

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @EJB
    void setFootballerService(FootballerService footballerService) {
        this.footballerService = footballerService;
    }

    @Getter
    @Setter
    private UUID id;

    @Getter
    @Setter
    private Footballer footballer;

    @Getter
    @Setter
    private UUID selectedClub;

    @PostConstruct
    public void init()
    {
        footballer = footballerService.getFootballerById(id);
    }

    public List<Club> getClubs() {
        return new ArrayList<>(clubService.getClubs());
    }

    public String save()
    {
        footballer.setClub(clubService.getClubById(selectedClub));
        footballerService.updateFootballer(footballer);
        return "/club/club_list.xhtml?faces-redirect=true";
    }

}
