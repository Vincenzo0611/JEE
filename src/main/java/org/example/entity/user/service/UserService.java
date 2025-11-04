package org.example.entity.user.service;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import lombok.NoArgsConstructor;
import org.example.entity.user.User;
import org.example.entity.user.repository.UserRepository;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

@RequestScoped
@NoArgsConstructor
public class UserService {
    @Inject
    private UserRepository repository;

    @Inject
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public Set<User> getAll() {
        return repository.getAll();
    }

    public User getById(UUID id) {
        return repository.getById(id);
    }

    public String getPortrait(UUID id) {
        return repository.getPortrait(id);
    }

    public void putPortrait(UUID id, String portrait) throws IOException {
        repository.putPortrait(id, portrait);
    }

    public void addUser(User user) {
        repository.addUser(user);
    }

    public void deletePortrait(UUID id)
    {
        repository.deletePortrait(id);
    }


}
