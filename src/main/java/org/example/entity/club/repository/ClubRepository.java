package org.example.entity.club.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.club.Club;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@NoArgsConstructor
@ApplicationScoped
public class ClubRepository {

    @Inject
    private FootballerRepository footballerRepository;

    private final Set<Club> clubs  = new HashSet<>();;

    public Set<Club> getClubs() {
        if(clubs.isEmpty())
            return null;
        return clubs;
    }

    public void addClub(Club club) {
        clubs.add(club);
    }

    public Club getClubById(UUID id) {
        for (Club club : clubs) {
            if (club.getId().equals(id))
                return club;
        }
        return null;
    }

    public void addFootballer(Footballer footballer) {
        Club club = footballer.getClub();
        if (club == null) return;

        Club existingClub = getClubById(club.getId());
        if (existingClub != null) {
            existingClub.getFootballers().add(footballer);
        }
    }

    public void removeFootballer(Footballer footballer) {
        Club club = footballer.getClub();
        if (club == null) return;
        Club existingClub = getClubById(club.getId());
        if (existingClub != null) {
            existingClub.getFootballers().remove(footballer);
        }
    }

    public void removeClub(Club club) {
        for (Footballer footballer : club.getFootballers()) {
            footballerRepository.deleteFootballer(footballer.getId());
        }
        clubs.remove(club);
    }

    public Club updateClub(UUID id, Club club) {
        Club c = this.getClubById(id);
        if(c != null) {
            c.setName(club.getName());
            c.setLeague(club.getLeague());
        }
        return c;
    }

}
