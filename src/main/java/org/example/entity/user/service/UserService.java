package org.example.entity.user.service;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.example.entity.footballer.Footballer;
import org.example.entity.user.User;
import org.example.entity.user.UserRoles;
import org.example.entity.user.repository.UserRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@LocalBean
@Stateless
@NoArgsConstructor(force = true)
public class UserService {
    @Inject
    private UserRepository repository;

    private final Pbkdf2PasswordHash passwordHash;

    @Inject
    public UserService(UserRepository repository, @SuppressWarnings("CdiInjectionPointsInspection") Pbkdf2PasswordHash passwordHash) {
        this.repository = repository;
        this.passwordHash = passwordHash;
    }

    public List<User> getAll() {
        return repository.getAll();
    }

    public User getById(UUID id) {
        Optional<User> user = repository.getById(id);
        return user.orElse(null);
    }

    public String getPortrait(UUID id) {
        return repository.getPortrait(id);
    }

    public void putPortrait(UUID id, String portrait) throws IOException {
        repository.putPortrait(id, portrait);
    }

    @PermitAll
    public void addUser(User user) {
        repository.addUser(user);
    }

    public void deletePortrait(UUID id)
    {
        repository.deletePortrait(id);
    }

    @PermitAll
    public void create(User user) {
        user.setPassword(passwordHash.generate(user.getPassword().toCharArray()));
        if(user.getRoles().isEmpty()) {
            user.setRoles(List.of(UserRoles.USER));
        }
        repository.addUser(user);
    }

}
