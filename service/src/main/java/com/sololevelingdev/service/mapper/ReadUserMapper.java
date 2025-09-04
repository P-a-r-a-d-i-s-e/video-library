package com.sololevelingdev.service.mapper;

import com.sololevelingdev.database.entity.User;
import com.sololevelingdev.service.dto.ReadUserDto;
import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class ReadUserMapper implements Mapper<User, ReadUserDto> {

    private static final ReadUserMapper INSTANCE = new ReadUserMapper();

    public ReadUserDto mapFrom(User object) {
        return ReadUserDto.builder()
                .id(object.getId().toString())
                .firstName(object.getFirstName())
                .lastName(object.getLastName())
                .email(object.getEmail())
                .role(object.getRole() == null ? "" : object.getRole().name())
                .build();
    }

    public static ReadUserMapper getInstance() {
        return INSTANCE;
    }
}
