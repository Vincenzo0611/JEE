package org.example.entity.club;

import jakarta.persistence.*;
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
@Entity
@Table(name ="clubs")
public class Club {

    @Id
    private UUID id;

    @Column(name="name")
    private String name;

    @Column(name="league")
    @Enumerated(EnumType.STRING)
    private League league;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL)
    List<Footballer> footballers;
}
