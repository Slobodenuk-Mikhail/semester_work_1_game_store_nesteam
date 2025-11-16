package ru.itis.DB.implementationRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.itis.DB.interfaceRepository.UserRepository;
import ru.itis.models.User;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryJdbcImpl implements UserRepository {

    private DataSource dataSource;

    static final String SQL_INSERT_INTO_USER_ACCOUNT = "INSERT INTO user_account (login, hash_password, email, role_id, balance, level, avatar_id) VALUES (?, ?, ?, 1, 0.00, 0, 0)";
    static final String SQL_FIND_USER_BY_LOGIN_OR_EMAIL = "SELECT id FROM user_account WHERE login = ? OR email = ?";
    static final String SQL_EXIST_USER_BY_ID = "SELECT id FROM user_account WHERE id = ?";
    static final String SQL_FIND_USER_PASSWORD_BY_LOGIN = "SELECT hash_password FROM user_account WHERE login = ?";
    static final String SQL_SELECT_BY_ID = "SELECT id, login, email, balance, level, avatar_id, role_id FROM user_account WHERE id = ?";
    static final String SQL_GET_ALL = "SELECT id, login, email, balance, level, avatar_id, role_id FROM user_account";
    static final String SQL_SELECT_USER_DATA_BY_LOGIN_OR_EMAIL = "SELECT id, login, email, balance, level, avatar_id, role_id FROM user_account WHERE login = ? OR email = ?";
    static final String SQL_TOP_UP_BALANCE = "UPDATE user_account SET balance = ROUND(CAST(balance + ? AS NUMERIC), 2) WHERE id = ?";
    static final String SQL_REDUCE_BALANCE = "UPDATE user_account SET balance = ROUND(CAST(balance - ? AS NUMERIC), 2) WHERE id = ?";
    static final String SQL_USER_LIBRARY = "SELECT game_id FROM purchases WHERE user_id = ?";
    static final String SQL_GAME_IS_BOUGHT = "SELECT user_id FROM purchases WHERE user_id = ? AND game_id = ?";
    static final String SQL_UPDATE_LEVEL = "UPDATE user_account " +
                                            "SET level = (" +
                                            "SELECT COALESCE(SUM(a.experience), 0) " +
                                            "FROM user_ach ua " +
                                            "JOIN achievements a ON ua.ach_id = a.id " +
                                            "WHERE ua.user_id = user_account.id " +
                                            ") " +
                                            "WHERE id = ?";
    static final String SQL_DELETE = "DELETE FROM user_account WHERE id = ?";
    static final String SQL_UPDATE_USER = "UPDATE user_account SET login = ?, email = ?, hash_password = ?, avatar_id = ? WHERE id = ?";
    static final String SQL_UPDATE_USER_WITHOUT_PASSWORD = "UPDATE user_account SET login = ?, email = ?, avatar_id = ? WHERE id = ?";

    public UserRepositoryJdbcImpl (DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean save(User user) throws SQLException {

        Connection connection = dataSource.getConnection();
        if (userExistByLoginOrEmail(user.getLogin(), user.getEmail())) {
            return false;
        }

        try (PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_INTO_USER_ACCOUNT)) {
            preparedStatement.setString(1, user.getLogin());
            preparedStatement.setString(2, user.getHashPassword());
            preparedStatement.setString(3, user.getEmail());

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public boolean gameIsBought(long userId, long gameId) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GAME_IS_BOUGHT)
        ) {

            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, gameId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }

        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    public boolean userExistByLoginOrEmail(String login, String email) {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_USER_BY_LOGIN_OR_EMAIL)
        ) {

            preparedStatement.setString(1, login);
            preparedStatement.setString(2, email);


            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }

        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean existsById(long userId) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_EXIST_USER_BY_ID)
        ) {

            preparedStatement.setLong(1, userId);


            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }

        }
    }

    @Override
    public boolean updateLevel(long userId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_LEVEL)
        ) {
            preparedStatement.setLong(1, userId);
            int rowsAffected = preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    @Override
    public boolean checkPasswordByLogin(String login, String password) {

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_USER_PASSWORD_BY_LOGIN)
        ) {

            preparedStatement.setString(1, login);

            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    String hashPassword = resultSet.getString("hash_password");
                    return passwordEncoder.matches(password, hashPassword);
                } else {
                    System.out.println("Не нашли пароль по этому логину/паролю");
                    return false;
                }

            }
        } catch (SQLException e){
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Optional<User> findById(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_BY_ID)
        ) {
            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    User user = userBuilderFromResultSet(resultSet);
                    return Optional.of(user);
                }
            }
        }
        System.out.println("По такому id никого не нашли");
        return Optional.empty();
    }

    private User userBuilderFromResultSet(ResultSet resultSet) throws SQLException {
        return User.builder()
                .id(resultSet.getLong("id"))
                .login(resultSet.getString("login"))
                .email(resultSet.getString("email"))
                .balance(resultSet.getDouble("balance"))
                .level(resultSet.getInt("level"))
                .avatarId(resultSet.getLong("avatar_id"))
                .roleId(resultSet.getInt("role_id"))
                .build();
    }

    public Optional<User> findByLoginOrEmail(String loginOrEmail) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_USER_DATA_BY_LOGIN_OR_EMAIL)
        ) {
            preparedStatement.setString(1, loginOrEmail);
            preparedStatement.setString(2, loginOrEmail);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    User user = userBuilderFromResultSet(resultSet);
                    System.out.println("Пользователь найден по логину/почте, его логин: " + user.getLogin());
                    return Optional.of(user);
                }
            }
        }
        System.out.println("По такому логину/почте никого не нашли");
        return Optional.empty();
    }

    @Override
    public boolean updateUser(User user) throws SQLException {
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_USER_WITHOUT_PASSWORD)
        ) {
            preparedStatement.setString(1, user.getLogin());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setObject(3, user.getAvatarId());
            preparedStatement.setLong(4, user.getId());

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }


    @Override
    public boolean delete(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_DELETE)
        ) {
            preparedStatement.setLong(1, id);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows == 1;
        }
    }

    @Override
    public boolean topUpBalance(Long id, float amount) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_TOP_UP_BALANCE)
        ) {
            preparedStatement.setFloat(1, amount);
            preparedStatement.setLong(2, id);
            int updateRows = preparedStatement.executeUpdate();
            System.out.println("Статус попытки пополнить баланс: " + (updateRows > 0));
            return updateRows > 0;

        }catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public List<Long> giveAllGameIdByUserId(Long userId) throws SQLException {
        List<Long> gameIdList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_USER_LIBRARY)
        ) {
            preparedStatement.setLong(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                gameIdList.add(resultSet.getLong("game_id"));
            }
            return gameIdList;
        }catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean reduceBalance(long userId, float amount) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_REDUCE_BALANCE)
        ) {
            preparedStatement.setFloat(1, amount);
            preparedStatement.setLong(2, userId);
            int updateRows = preparedStatement.executeUpdate();
            System.out.println("Статус попытки списать с баланса: " + (updateRows > 0));
            return updateRows > 0;

        }catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public List<User> findAll() throws SQLException {
        List<User> userList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                userList.add(userBuilderFromResultSet(resultSet));
            }
            return userList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }


}
