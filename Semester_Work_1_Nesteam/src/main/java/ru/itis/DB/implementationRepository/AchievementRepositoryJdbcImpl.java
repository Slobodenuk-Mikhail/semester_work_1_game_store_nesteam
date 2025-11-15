package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.AchievementRepository;
import ru.itis.models.Achievement;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AchievementRepositoryJdbcImpl implements AchievementRepository {

    private DataSource dataSource;

    private final String SQL_INSERT_INTO_ACHIEVEMENT = "INSERT INTO achievements (game_id, name, experience) VALUES (?, ?, ?)";
    private final String SQL_GET_ALL_GAMES_ACHIEVEMENT = "SELECT id, game_id, name, experience FROM achievements WHERE game_id = ?";
    private final String SQL_GET_ALL_USERS_ACHIEVEMENT = "SELECT a.id, a.game_id, a.name, a.experience FROM achievements a " +
                                                        "JOIN public.user_ach ua on a.id = ua.ach_id " +
                                                        "JOIN public.user_account u on u.id = ua.user_id " +
                                                        "WHERE u.id = ?";
    private final String SQL_GET_ALL = "SELECT id, game_id, name, experience FROM achievement";
    private final String SQL_FIND_BY_ID = "SELECT id, game_id, name, experience FROM achievement WHERE id = ?";
    private final String SQL_DELETE = "DELETE FROM achievements WHERE id = ?";

    public AchievementRepositoryJdbcImpl(DataSource dataSource){
        this.dataSource = dataSource;
    }

    @Override
    public boolean save(Achievement achievement) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_INTO_ACHIEVEMENT)
        ) {
            preparedStatement.setLong(1, achievement.getGame_id());
            preparedStatement.setString(2, achievement.getName());
            if (achievement.getNumOfExperience() <= 1000 && achievement.getNumOfExperience() >= 100){
                preparedStatement.setInt(3, achievement.getNumOfExperience());
            }
            else {
                System.out.println("Некорректное количество опыта");
                return false;
            }
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public List<Achievement> getAllGamesAchievement(long gameId) throws SQLException {
        List<Achievement> achievementList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL_GAMES_ACHIEVEMENT)
        ) {
            preparedStatement.setLong(1, gameId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                achievementList.add(achievementBuilderFromResultSet(resultSet));
            }
            return achievementList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    private Achievement achievementBuilderFromResultSet(ResultSet resultSet) throws SQLException{
        return Achievement.builder()
                .id(resultSet.getLong("id"))
                .game_id(resultSet.getLong("game_id"))
                .name(resultSet.getString("name"))
                .NumOfExperience(resultSet.getInt("experience"))
                .build();
    }

    @Override
    public List<Achievement> getAllUsersAchievement(long userId) throws SQLException {
        List<Achievement> achievementList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL_USERS_ACHIEVEMENT)
        ) {
            preparedStatement.setLong(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                achievementList.add(achievementBuilderFromResultSet(resultSet));
            }
            return achievementList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean delete(long achId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_DELETE)
        ) {
            preparedStatement.setLong(1, achId);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public List<Achievement> findAll() throws SQLException {
        List<Achievement> achievementList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                achievementList.add(achievementBuilderFromResultSet(resultSet));
            }
            return achievementList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Optional<Achievement> findById(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_ID)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Achievement achievement = achievementBuilderFromResultSet(resultSet);
                return Optional.of(achievement);
            }
            return Optional.empty();

        } catch (SQLException e){
            throw new IllegalStateException(e);
        }
    }
}
