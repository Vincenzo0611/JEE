package org.example.entity.footballer.view;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.service.FootballerService;

import java.io.Serializable;
import java.util.UUID;

@ViewScoped
@Named
public class FootballerDetails implements Serializable {
    @Setter
    @Getter
    private UUID id;

    private FootballerService footballerService;

    @EJB
    void setFootballerService(FootballerService footballerService) {
        this.footballerService = footballerService;
    }


    public Footballer getFootballer() {
        return footballerService.getFootballerById(id);
    }
}
