package com.sololevelingdev.database.dao;

import com.sololevelingdev.database.entity.Role;
import com.sololevelingdev.database.entity.User;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import static java.sql.Statement.RETURN_GENERATED_KEYS;
import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class UserDao implements Dao<Integer, User, Connection> {

    private static final UserDao INSTANCE = new UserDao();

    private static final String SAVE_SQL = """
            INSERT INTO "user" (first_name, last_name, email, password)
            VALUES (?, ?, ?, ?)
            """;
    private static final String FIND_ALL_SQL = """
            SELECT id,
                   first_name,
                   last_name,
                   email,
                   password,
                   role
            FROM "user"
            """;
    private static final String FIND_BY_ID_SQL = FIND_ALL_SQL + """
            WHERE id = ?
            """;
    private static final String FIND_BY_EMAIL_SQL = """
            SELECT 1
            FROM "user"
            WHERE email = ?
            """;
    private static final String FIND_BY_EMAIL_AND_PASSWORD_SQL = FIND_ALL_SQL + """
            WHERE email = ? AND password = ?
            """;
    private static final String UPDATE_SQL = """
            UPDATE "user"
            SET first_name = ?,
                last_name = ?,
                email = ?,
                password = ?,
                role = ?
            WHERE id = ?
            """;
    private static final String DELETE_SQL = """
            DELETE FROM "user"
            WHERE id = ?
            """;

    @Override
    @SneakyThrows
    public User save(User entity, Connection connection) {
        var preparedStatement = connection.prepareStatement(SAVE_SQL, RETURN_GENERATED_KEYS);
        preparedStatement.setObject(1, entity.getFirstName());
        preparedStatement.setObject(2, entity.getLastName());
        preparedStatement.setObject(3, entity.getEmail());
        preparedStatement.setObject(4, entity.getPassword());

        preparedStatement.executeUpdate();

        var generatedKeys = preparedStatement.getGeneratedKeys();
        generatedKeys.next();
        entity.setId(generatedKeys.getObject("id", Integer.class));

        return entity;
    }

    @Override
    public List<User> finaAll(Connection connection) {
        return List.of();
    }

    @Override
    public Optional<User> findById(Integer id, Connection connection) {
        return Optional.empty();
    }

    @SneakyThrows
    public boolean findByEmail(String email, Connection connection) {
        var preparedStatement = connection.prepareStatement(FIND_BY_EMAIL_SQL);
        preparedStatement.setString(1, email);

        var resultSet = preparedStatement.executeQuery();

        return resultSet.next();
    }

    @SneakyThrows
    public Optional<User> findByEmailAndPassword(String email, String password, Connection connection) {
        var preparedStatement = connection.prepareStatement(FIND_BY_EMAIL_AND_PASSWORD_SQL);
        preparedStatement.setString(1, email);
        preparedStatement.setString(2, password);

        var resultSet = preparedStatement.executeQuery();
        User user = null;
        if (resultSet.next()) {
            user = buildEntity(resultSet);
        }

        return Optional.ofNullable(user);
    }

    @Override
    public void update(User entity, Connection connection) {

    }

    @Override
    public boolean delete(User id, Connection connection) {
        return false;
    }

    public static UserDao getInstance() {
        return INSTANCE;
    }

    @SneakyThrows
    private User buildEntity(ResultSet resultSet) {
        return User.builder()
                .id(resultSet.getObject("id", Integer.class))
                .firstName(resultSet.getObject("first_name", String.class))
                .lastName(resultSet.getObject("last_name", String.class))
                .email(resultSet.getObject("email", String.class))
                .password(resultSet.getObject("password", String.class))
                .role(Role.find(resultSet.getObject("role", String.class)).orElse(null))
                .build();
    }
}
