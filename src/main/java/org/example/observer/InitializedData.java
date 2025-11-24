package org.example.observer;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import org.example.entity.League;
import org.example.entity.club.Club;
import org.example.entity.club.repository.ClubRepository;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;
import org.example.entity.footballer.service.FootballerService;
import org.example.entity.user.User;
import org.example.entity.user.UserRoles;
import org.example.entity.user.repository.UserRepository;
import org.example.entity.user.service.UserService;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;

@Singleton
@Startup
@TransactionAttribute(value = TransactionAttributeType.NOT_SUPPORTED)
@DeclareRoles({UserRoles.ADMIN, UserRoles.USER})
@DependsOn("InitializeAdminService")
@RunAs(UserRoles.ADMIN)
@NoArgsConstructor
public class InitializedData{
    private ClubService clubService;

    private FootballerService footballerService;

    private UserService userService;

    @Inject
    private UserRepository userRepository;

    @EJB
    void setUserService(UserService userService) {
        this.userService = userService;
    }

    @EJB
    void setClubService(ClubService clubService) {
        this.clubService = clubService;
    }

    @EJB
    void setFootballerService(FootballerService footballerService) {
        this.footballerService = footballerService;
    }

    @PostConstruct
    @SneakyThrows
    private void init() {

        if (userRepository.getById(UUID.fromString("14d59f3a-057c-44d5-825a-19295a6600a2")).isEmpty()) {
            User admin = User.builder()
                    .id(UUID.fromString("14d59f3a-057c-44d5-825a-19295a6600a2"))
                    .username("admin")
                    .email("admin@jee.example.com")
                    .password("adminadmin")
                    .roles(List.of(UserRoles.ADMIN, UserRoles.USER))
                    .build();


            userService.create(admin);

            Club club1 = Club.builder()
                    .id(UUID.fromString("47fc4252-9c4e-4b61-8042-05648be14bc0"))
                    .name("FC Barcelona")
                    .league(League.LaLiga)
                    .build();
            Club club2 = Club.builder()
                    .id(UUID.randomUUID())
                    .name("Real Madrid")
                    .league(League.LaLiga)
                    .build();
            clubService.addClub(club1);
            clubService.addClub(club2);

            User user1 = User.builder().
                    id(UUID.randomUUID())
                    .username("daniel")
                    .password("useruser")
                    .email("user1@example.com")
                    .roles(List.of(UserRoles.USER))
                    .build();

            User user2 = User.builder().
                    id(UUID.randomUUID())
                    .username("user2")
                    .password("useruser")
                    .email("user2@example.com")
                    .roles(List.of(UserRoles.USER))
                    .build();

            userService.create(user1);
            userService.create(user2);

            Footballer footballer1 = Footballer.builder()
                    .id(UUID.randomUUID())
                    .name("Robert")
                    .surname("Lewandowski")
                    .league(League.LaLiga)
                    .age(37)
                    .club(club1)
                    .owner(user1)
                    .build();
            Footballer footballer2 = Footballer.builder()
                    .id(UUID.randomUUID())
                    .name("Lamine")
                    .surname("Yamal")
                    .league(League.LaLiga)
                    .age(18)
                    .club(club1)
                    .owner(user2)
                    .build();
            Footballer footballer3 = Footballer.builder()
                    .id(UUID.randomUUID())
                    .name("Kylian")
                    .surname("Mbappe")
                    .age(26)
                    .league(League.LaLiga)
                    .club(club2)
                    .owner(user1)
                    .build();
            Footballer footballer4 = Footballer.builder()
                    .id(UUID.randomUUID())
                    .name("Federico")
                    .surname("Valverde")
                    .age(27)
                    .league(League.LaLiga)
                    .club(club2)
                    .owner(user2)
                    .build();


            footballerService.addFootballer(footballer1);
            footballerService.addFootballer(footballer2);
            footballerService.addFootballer(footballer3);
            footballerService.addFootballer(footballer4);
        }
    }

    @SneakyThrows
    private byte[] getResourceAsByteArray(String name) {
        try (InputStream is = this.getClass().getResourceAsStream(name)) {
            if (is != null) {
                return is.readAllBytes();
            } else {
                throw new IllegalStateException("Unable to get resource %s".formatted(name));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
