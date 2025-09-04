package com.sololevelingdev.service.mapper;

import com.sololevelingdev.database.entity.User;
import com.sololevelingdev.service.dto.CreateUserDto;
import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class CreateUserMapper implements Mapper<CreateUserDto, User> {

    private static final CreateUserMapper INNSTANCE = new CreateUserMapper();

    public User mapFrom(CreateUserDto object) {
        return User.builder()
                .firstName(object.getFirstName())
                .lastName(object.getLastName())
                .email(object.getEmail())
                .password(object.getCreatePassword())
                .build();
    }

    public static CreateUserMapper getInstance() {
        return INNSTANCE;
    }
}
