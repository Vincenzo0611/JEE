package org.example.entity.user.dto;

import lombok.*;

import java.util.List;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@ToString
@AllArgsConstructor
@EqualsAndHashCode
public class UsersGet {
    private List<UserGet> users;
}
