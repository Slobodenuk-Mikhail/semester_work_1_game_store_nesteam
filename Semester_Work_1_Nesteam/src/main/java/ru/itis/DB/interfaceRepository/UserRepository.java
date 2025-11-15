package ru.itis.DB.interfaceRepository;

import ru.itis.models.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User>{
    boolean checkPasswordByLogin(String login, String password) throws SQLException;
    boolean topUpBalance(Long id, float amount) throws SQLException;
    List<Long> giveAllGameIdByUserId(Long userId) throws SQLException;
    boolean gameIsBought(long userId, long gameId) throws SQLException;
    boolean addGame(long userId, long gameId) throws SQLException;
    boolean reduceBalance(long userId, float amount) throws SQLException;
    boolean updateLogin(String newLogin) throws SQLException;
    boolean updateEmail(String newEmail) throws SQLException;
    boolean updatePassword(String newPassword) throws SQLException;
    Optional<User> findByLoginOrEmail(String login) throws SQLException;
    boolean updateLevel(long userId) throws SQLException;
}
