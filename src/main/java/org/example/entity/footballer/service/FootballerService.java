package org.example.entity.footballer.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;

import java.util.Set;
import java.util.UUID;

@ApplicationScoped
@NoArgsConstructor
public class FootballerService {
    @Inject
    private FootballerRepository footballerRepository;

    public Set<Footballer> getFootballers() {
        return footballerRepository.getAll();
    }

    public Footballer getFootballerById(UUID id) {
        return footballerRepository.getFootballer(id);
    }

    public Set<Footballer> getFootballers(UUID club_id) {
        return footballerRepository.getFootballers(club_id);
    }

    public  void addFootballer(Footballer footballer) {
        footballerRepository.addFootballer(footballer);
    }

    public void deleteFootballer(Footballer footballer) {
        footballerRepository.deleteFootballer(footballer.getId());
    }

    public void createFootballer(Footballer footballer) {
        footballerRepository.addFootballer(footballer);
    }

    public void updateFootballer(Footballer footballer) {
        footballerRepository.updateFootballer(footballer);
    }
}
