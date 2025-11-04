package org.example.entity.footballer.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.club.repository.ClubRepository;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.service.FootballerService;
import org.example.entity.user.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
@NoArgsConstructor
public class FootballerRepository {

    private final Set<Footballer> footballers = new HashSet<>();

    @Inject
    private ClubRepository clubRepository;

    @Inject
    private UserRepository userRepository;

    public Set<Footballer> getAll()
    {
        if(footballers.isEmpty())
            return null;
        return footballers;
    }

    public Set<Footballer> getFootballers(UUID club_id) {
        if(footballers.isEmpty())
            return null;
        return footballers.stream()
                .filter(f -> f.getClub() != null && club_id.equals(f.getClub().getId()))
                .collect(Collectors.toSet());
    }

    public Footballer getFootballer(UUID id) {
        if(footballers.isEmpty())
            return null;
        return footballers.stream().filter(f -> f.getId().equals(id)).findFirst().orElse(null);
    }

    public void addFootballer(Footballer footballer)
    {
        footballers.add(footballer);
        clubRepository.addFootballer(footballer);
        userRepository.addFootballer(footballer);
    }

    public void deleteFootballer(UUID id)
    {
        Footballer footballer = getFootballer(id);
        footballers.remove(footballer);
        clubRepository.removeFootballer(footballer);
        userRepository.removeFootballer(footballer);
    }

    public  void updateFootballer(Footballer footballer)
    {
        deleteFootballer(footballer.getId());
        addFootballer(footballer);
    }
}
