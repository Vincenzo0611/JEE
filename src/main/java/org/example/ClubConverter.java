package org.example;

import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;
import jakarta.mail.util.LineInputStream;
import org.example.entity.club.Club;
import org.example.entity.club.service.ClubService;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@FacesConverter(forClass = Club.class)
public class ClubConverter implements Converter<Club> {

    private ClubService clubService;

    private List<Club> clubs = clubService.getClubs();

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }


    @Override
    public Club getAsObject(FacesContext context, UIComponent uiComponent, String value)
    {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return getClubById(UUID.fromString(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent uiComponent, Club entity) {
        if (entity == null) return "";
        return entity.getId().toString();
    }

    public Club getClubById(UUID id) {
        for(Club club : clubs) {
            if(club.getId().equals(id)) {
                return club;
            }
        }
        return null;
    }
}
