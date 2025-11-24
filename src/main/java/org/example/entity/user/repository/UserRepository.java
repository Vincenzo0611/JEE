package org.example.entity.user.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.NoArgsConstructor;
import org.example.FileManager;
import org.example.entity.club.Club;
import org.example.entity.footballer.Footballer;
import org.example.entity.user.User;

import java.io.IOException;
import java.util.*;

@ApplicationScoped
@NoArgsConstructor
public class UserRepository {

    private EntityManager em;

    @PersistenceContext
    public void setEm(EntityManager em) {
        this.em = em;
    }


    public List<User> getAll() {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    public Optional<User> getById(UUID id) {
        return Optional.ofNullable(em.find(User.class, id));
    }

    public Optional<User> findByUsername(String username) {
        try {
            return Optional.ofNullable(em.createQuery("select u from User u where u.username = :username", User.class)
                    .setParameter("username", username).getSingleResult());
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }

    public String getPortrait(UUID id)
    {
        User user = this.getById(id).orElse(null);
        if(user == null)
            return null;
        return user.getPortrait();
    }

    public void putPortrait(UUID id, String portraitpath) throws IOException {
        User user = this.getById(id).orElse(null);
        if(user == null)
            return;
        user.setPortrait(portraitpath);
    }

    public void addUser(User user) {
        em.persist(user);
    }

    public void deletePortrait(UUID id) {

        FileManager.deleteFile(this.getPortrait(id));
        User user = this.getById(id).orElse(null);
        if(user == null)
            return;
        user.setPortrait(null);
    }
}
