package com.sololevelingdev.service.service;

import com.sololevelingdev.database.dao.UserDao;
import com.sololevelingdev.service.dto.CreateUserDto;
import com.sololevelingdev.service.dto.ReadUserDto;
import com.sololevelingdev.service.exception.ValidationException;
import com.sololevelingdev.service.mapper.CreateUserMapper;
import com.sololevelingdev.service.mapper.ReadUserMapper;
import com.sololevelingdev.service.util.ConnectionPool;
import com.sololevelingdev.service.validator.CreateUserValidator;
import com.sololevelingdev.service.validator.ValidationResult;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.util.Optional;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class UserService {

    private static final UserService INSTANCE = new UserService();

    private final UserDao userDao = UserDao.getInstance();
    private final ReadUserMapper readUserMapper = ReadUserMapper.getInstance();
    private final CreateUserMapper createUserMapper = CreateUserMapper.getInstance();
    private final CreateUserValidator createUserValidator = CreateUserValidator.getInstance();

    @SneakyThrows
    public Optional<ReadUserDto> login(String email, String password) {
        try (var connection = ConnectionPool.get()) {
            return userDao.findByEmailAndPassword(email, password, connection)
                    .map(readUserMapper::mapFrom);
        }

    }

    @SneakyThrows
    public Integer create(CreateUserDto userDto) {
        var validationResult = createUserValidator.isValid(userDto);
        if (!validationResult.isValid()) {
            throw new ValidationException(validationResult.getErrors());
        }
        var userEntity = createUserMapper.mapFrom(userDto);
        try (var connection = ConnectionPool.get()) {
            userDao.save(userEntity, connection);
        }

        return userEntity.getId();
    }

    public static UserService getInstance() {
        return INSTANCE;
    }
}
