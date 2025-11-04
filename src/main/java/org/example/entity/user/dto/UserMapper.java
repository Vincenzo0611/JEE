package org.example.entity.user.dto;

import org.example.entity.user.User;

import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {
    public static UserGet toUserGet(User user) {
        return new UserGet(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFootballers().toString()
        );
    }

    public static UsersGet toUsersGet(Set<User> users) {
        Set<UserGet> userGetList = users.stream()
                .map(UserMapper::toUserGet)
                .collect(Collectors.toSet());
        return new UsersGet(userGetList);
    }

}
