package org.example.entity.user.dto;

import org.example.entity.user.User;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {
    public static UserGet toUserGet(User user) {
        return new UserGet(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }

    public static UsersGet toUsersGet(List<User> users) {
        List<UserGet> userGetList = users.stream()
                .map(UserMapper::toUserGet)
                .collect(Collectors.toList());
        return new UsersGet(userGetList);
    }

}
