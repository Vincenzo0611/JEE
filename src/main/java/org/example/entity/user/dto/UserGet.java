package org.example.entity.user.dto;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class UserGet {
    private UUID id;

    private String username;

    private String email;

    private String footballers;

}
