package org.example.entity.club.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.example.entity.club.Club;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;

import java.util.*;

@NoArgsConstructor
@ApplicationScoped
public class ClubRepository {

    private EntityManager em;

    @PersistenceContext
    public void setEm(EntityManager em) {
        this.em = em;
    }

    public List<Club> getClubs() {
        return em.createQuery("SELECT c FROM Club c", Club.class).getResultList();
    }

    public void addClub(Club club) {
        em.persist(club);
    }

    public Optional<Club> getClubById(UUID id) {
        return Optional.ofNullable(em.find(Club.class, id));
    }

    public Optional<Club> getClubByName(String name) {
        try {
            Club club = em.createQuery("SELECT c FROM Club c WHERE c.name = :name", Club.class)
                    .setParameter("name", name)
                    .getSingleResult();
            return Optional.of(club);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Transactional
    public void removeClub(Club club) {
        Club clubmanaged = em.find(Club.class, club.getId());
        if (clubmanaged != null) {
            em.createQuery("SELECT f FROM Footballer f WHERE f.club.id = :clubid")
                    .setParameter("clubid", club.getId())
                    .getResultList()
                    .forEach(footballer -> {
                        em.remove(footballer);
                    });
            em.remove(clubmanaged);
        }
    }
    public Club updateClub(UUID id, Club club) {
        club.setId(id);
        return em.merge(club);
    }

}
