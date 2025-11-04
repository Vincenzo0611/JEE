package org.example.entity.club;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.entity.League;
import org.example.entity.footballer.Footballer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Club {
    private UUID id;
    private String name;
    private League league;
    @Builder.Default
    private List<Footballer> footballers = new ArrayList<>();
}
