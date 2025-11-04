package org.example.entity.user.repository;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.NoArgsConstructor;
import org.example.FileManager;
import org.example.entity.club.Club;
import org.example.entity.footballer.Footballer;
import org.example.entity.user.User;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@ApplicationScoped
@NoArgsConstructor
public class UserRepository {
    private final Set<User> users = new HashSet<>();

    public Set<User> getAll() {
        if(users.isEmpty())
            return null;
        return users;
    }

    public User getById(UUID id) {
        for(User user : users) {
            if(user.getId().equals(id))
            {
                return user;
            }
        }
        return null;
    }

    public String getPortrait(UUID id)
    {
        if(this.getById(id) == null)
            return null;
        return this.getById(id).getPortrait();
    }

    public void putPortrait(UUID id, String portraitpath) throws IOException {
        this.getById(id).setPortrait(portraitpath);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void deletePortrait(UUID id) {

        FileManager.deleteFile(this.getPortrait(id));
        this.getById(id).setPortrait(null);
    }

    public void addFootballer(Footballer footballer) {
        User user = footballer.getUser();
        if (user == null) return;

        User existingUser = getById(user.getId());
        if (existingUser != null) {
            existingUser.getFootballers().add(footballer);
        }
    }

    public void removeFootballer(Footballer footballer) {
        User user = footballer.getUser();
        if (user == null) return;
        User existingUser = getById(user.getId());
        if (existingUser != null) {
            existingUser.getFootballers().remove(footballer);
        }
    }
}
