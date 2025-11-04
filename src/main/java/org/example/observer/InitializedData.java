package org.example.observer;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import lombok.SneakyThrows;
import org.example.entity.League;
import org.example.entity.club.Club;
import org.example.entity.club.repository.ClubRepository;
import org.example.entity.club.service.ClubService;
import org.example.entity.footballer.Footballer;
import org.example.entity.footballer.repository.FootballerRepository;
import org.example.entity.footballer.service.FootballerService;
import org.example.entity.user.User;
import org.example.entity.user.service.UserService;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@ApplicationScoped
public class InitializedData{
    @Inject
    private UserService userService;

    @Inject
    private ClubService clubService;

    @Inject
    private FootballerService footballerService;

    private final RequestContextController requestContextController;

    @Inject
    public InitializedData(RequestContextController requestContextController, UserService userService) {
        this.requestContextController = requestContextController;
        this.userService = userService;
    }

    public void contextInitialized(@Observes @Initialized(ApplicationScoped.class) Object init) {
        init();
    }

    @SneakyThrows
    private void init() {
        requestContextController.activate();

        User admin = User.builder()
                .id(UUID.fromString("8c14bce5-fb8e-4c56-a877-93b5b9eb63fc"))
                .username("Jan Kowalski")
                .email("jan@example.com")
                .password("adminadmin")
                .build();

        User user1 = User.builder()
                .id(UUID.fromString("3c6f1eb1-8069-44ab-988f-d7fed2b65d87"))
                .username("Anna Nowak")
                .email("anna.nowak@example.com")
                .password("haslo123")
                .build();

        User user2 = User.builder()
                .id(UUID.fromString("f85d0d9a-6b5a-4a4d-9c92-3b02bb2c7a21"))
                .username("Piotr Zieliński")
                .email("piotr.zielinski@example.com")
                .password("piotrpass")
                .build();

        User user3 = User.builder()
                .id(UUID.fromString("b7234f1a-82dc-49c9-bf1a-cc61d20e6e33"))
                .username("Katarzyna Wiśniewska")
                .email("kasia.w@example.com")
                .password("kasia789")
                .build();

        userService.addUser(admin);
        userService.addUser(user1);
        userService.addUser(user2);
        userService.addUser(user3);

        Club club1 = Club.builder()
                .id(UUID.randomUUID())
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

        Footballer footballer1 = Footballer.builder()
                .id(UUID.randomUUID())
                .name("Robert")
                .surname("Lewandowski")
                .league(League.LaLiga)
                .age(37)
                .club(club1)
                .user(user1)
                .build();
        Footballer footballer2 = Footballer.builder()
                .id(UUID.randomUUID())
                .name("Lamine")
                .surname("Yamal")
                .league(League.LaLiga)
                .age(18)
                .club(club1)
                .user(user2)
                .build();
        Footballer footballer3 = Footballer.builder()
                .id(UUID.randomUUID())
                .name("Kylian")
                .surname("Mbappe")
                .age(26)
                .league(League.LaLiga)
                .club(club2)
                .user(user1)
                .build();
        Footballer footballer4 = Footballer.builder()
                .id(UUID.randomUUID())
                .name("Federico")
                .surname("Valverde")
                .age(27)
                .league(League.LaLiga)
                .club(club2)
                .user(user2)
                .build();


        footballerService.addFootballer(footballer1);
        footballerService.addFootballer(footballer2);
        footballerService.addFootballer(footballer3);
        footballerService.addFootballer(footballer4);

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
