package org.example.entity.footballer.view;

import jakarta.annotation.PostConstruct;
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
public class FootballerCreate implements Serializable {
    @Inject
    private FootballerService footballerService;

    @Inject
    private ClubService clubService;

    @Getter
    @Setter
    private UUID selectedClub = null;

    @Getter
    @Setter
    private Footballer footballer = Footballer.builder()
            .id(UUID.randomUUID())
            .name("")
            .surname("")
            .club(null)
            .build();


    public List<Club> getClubs() {
        return new ArrayList<>(clubService.getClubs());
    }

    public String save() {
        footballer.setClub(clubService.getClubById(selectedClub));
        footballerService.createFootballer(footballer);
        return "/club/club_list.xhtml?faces-redirect=true";
    }
}
