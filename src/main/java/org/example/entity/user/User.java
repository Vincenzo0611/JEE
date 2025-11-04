package org.example.entity.user;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.entity.footballer.Footballer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@ToString(callSuper = true)
@EqualsAndHashCode
public class User {

    private UUID id;

    private String username;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private String password;

    private String email;

    @Builder.Default
    private List<Footballer> footballers = new ArrayList<>();

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private String portrait;

}
