package org.example.entity.club.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.annotation.View;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.club.Club;
import org.example.entity.club.repository.ClubRepository;

import java.io.Serializable;
import java.util.*;

@ApplicationScoped
@NoArgsConstructor
public class ClubService {
    @Inject
    private ClubRepository clubRepository;

    public Set<Club> getClubs() {
        return clubRepository.getClubs();
    }

    public Club getClubById(UUID id) {
        return clubRepository.getClubById(id);
    }

    public void addClub(Club club) {
        clubRepository.addClub(club);
    }

    public void deleteClub(Club club) {
        clubRepository.removeClub(club);
    }

    public void createClub(Club club) {
        clubRepository.addClub(club);
    }

    public Club updateClub(UUID id, Club club) {
        return clubRepository.updateClub(id, club);
    }

}
