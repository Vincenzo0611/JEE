package org.example.entity.footballer;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.entity.club.Club;
import org.example.entity.League;
import org.example.entity.user.User;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Footballer {
    @Id
    private UUID id;

    private String name;

    private String surname;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private League league;

    @ManyToOne
    @JoinColumn(name="club_id")
    private Club club;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="owner_id")
    private User owner;

    @Override
    public String toString() {
        return name + " " + surname;
    }

}
