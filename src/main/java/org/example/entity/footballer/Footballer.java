package org.example.entity.footballer;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.example.entity.club.Club;
import org.example.entity.League;
import org.example.entity.user.User;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
public class Footballer {
    private UUID id;
    private String name;
    private String surname;
    private Integer age;
    private League league;
    private Club club;
    private User user;


    @Override
    public String toString() {
        return name + " " + surname +  " - Klub: " + club.getName();
    }

}
