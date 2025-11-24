package org.example.entity.footballer.service;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.example.entity.League;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import jakarta.security.enterprise.SecurityContext;
import org.example.entity.user.User;
import org.example.entity.user.UserRoles;
import org.example.entity.user.repository.UserRepository;


@LocalBean
@Stateless
@NoArgsConstructor(force = true)
public class FootballerService {
    @Inject
    private FootballerRepository footballerRepository;

    @Inject
    private UserRepository userRepository;

    private final SecurityContext securityContext;

    @Inject
    public FootballerService(@SuppressWarnings("CdiInjectionPointsInspection") SecurityContext securityContext) {
        this.securityContext = securityContext;
    }

    @RolesAllowed(UserRoles.USER)
    public List<Footballer> getFootballers() {

        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            return footballerRepository.getAll();
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        return footballerRepository.getAll(user);
    }

    @RolesAllowed(UserRoles.USER)
    public Footballer getFootballerById(UUID id) {
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            Optional<Footballer> footballer = footballerRepository.getFootballer(id);
            return footballer.orElse(null);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        Optional<Footballer> footballer = footballerRepository.getFootballer(id, user);
        return footballer.orElse(null);
    }

    @RolesAllowed(UserRoles.USER)
    public List<Footballer> getFootballers(UUID club_id) {
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            return footballerRepository.getFootballers(club_id);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);

        return footballerRepository.getFootballers(club_id, user);
    }

    @RolesAllowed(UserRoles.USER)
    public  void addFootballer(Footballer footballer) {
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            footballerRepository.addFootballer(footballer);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        footballerRepository.addFootballer(footballer, user);

    }

    @RolesAllowed(UserRoles.USER)
    public void deleteFootballer(Footballer footballer) {
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            footballerRepository.delete(footballer);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        Optional<Footballer> footballerOptional = footballerRepository.getFootballer(footballer.getId());
        if(footballerOptional.isPresent() && footballerOptional.get().getOwner().equals(user)) {
            footballerRepository.delete(footballer);
        }
    }

    @RolesAllowed(UserRoles.USER)
    public void createFootballer(Footballer footballer) {

        Footballer newFootballer = Footballer.builder()
                .id(footballer.getId())
                .name(footballer.getName())
                .surname(footballer.getSurname())
                .age(footballer.getAge())
                .league(footballer.getLeague())
                .club(footballer.getClub())
                .build();
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            footballerRepository.addFootballer(newFootballer);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        footballerRepository.addFootballer(newFootballer, user);
    }

    @RolesAllowed(UserRoles.USER)
    public void updateFootballer(Footballer footballer) {
        if (securityContext.isCallerInRole(UserRoles.ADMIN)) {
            footballerRepository.updateFootballer(footballer);
        }
        User user = userRepository.findByUsername(securityContext.getCallerPrincipal().getName())
                .orElseThrow(IllegalStateException::new);
        Optional<Footballer> footballerOptional = footballerRepository.getFootballer(footballer.getId());
        if(footballerOptional.isPresent() && footballerOptional.get().getOwner().equals(user)) {
            footballerRepository.updateFootballer(footballer);
        }
    }
}
