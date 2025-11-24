package org.example.entity.footballer.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.club.Club;
import org.example.entity.club.repository.ClubRepository;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.service.FootballerService;
import org.example.entity.user.User;
import org.example.entity.user.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
@ApplicationScoped
@NoArgsConstructor
public class FootballerRepository {

    private EntityManager em;

    @PersistenceContext
    public void setEm(EntityManager em) {
        this.em = em;
    }

    public List<Footballer> getAll()
    {
        return em.createQuery("SELECT f FROM Footballer f", Footballer.class).getResultList();
    }

    public List<Footballer> getAll(User user)
    {
        return em.createQuery("SELECT f FROM Footballer f WHERE f.user = :user", Footballer.class).setParameter("user", user).getResultList();
    }


    public List<Footballer> getFootballers(UUID club_id) {
        return em.createQuery("SELECT f FROM Footballer f WHERE f.club.id = :cid", Footballer.class)
                .setParameter("cid", club_id)
                .getResultList();
    }

    public List<Footballer> getFootballers(UUID club_id, User user) {
        return em.createQuery("SELECT f FROM Footballer f WHERE f.club.id = :cid and f.user = :user", Footballer.class)
                .setParameter("cid", club_id)
                .setParameter("user", user)
                .getResultList();
    }

    public Optional<Footballer> getFootballer(UUID id, User user) {
            return Optional.ofNullable(em.createQuery("select f from Footballer f where f.id = :id and f.user = :user",Footballer.class)
                    .setParameter("user", user)
                    .setParameter("id", id)
                    .getSingleResult());
    }


    public Optional<Footballer> getFootballer(UUID id) {

        return Optional.ofNullable(em.find(Footballer.class, id));
    }

    public void addFootballer(Footballer footballer)
    {
        em.persist(footballer);
    }

    public void addFootballer(Footballer footballer, User user)
    {
        footballer.setOwner(user);
        em.persist(footballer);
    }

    public void delete(Footballer footballer) {
        em.remove(em.find(Footballer.class, footballer.getId()));
    }

    public  void updateFootballer(Footballer footballer)
    {
        em.merge(footballer);
    }
}
