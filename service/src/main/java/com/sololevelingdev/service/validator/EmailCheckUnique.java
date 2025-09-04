package com.sololevelingdev.service.validator;

import com.sololevelingdev.database.dao.UserDao;
import com.sololevelingdev.service.util.ConnectionPool;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class EmailCheckUnique {

    private static final UserDao userDao = UserDao.getInstance();

    @SneakyThrows
    public static boolean isUnique(String email) {
        try (var connection = ConnectionPool.get()){
            return !userDao.findByEmail(email, connection);
        }
    }
}
