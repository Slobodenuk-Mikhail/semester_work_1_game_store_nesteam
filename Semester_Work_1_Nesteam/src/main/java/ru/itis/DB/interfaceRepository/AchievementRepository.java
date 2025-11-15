package ru.itis.DB.interfaceRepository;

import ru.itis.models.Achievement;

import java.sql.SQLException;
import java.util.List;

public interface AchievementRepository extends CrudRepository<Achievement> {
    List<Achievement> getAllGamesAchievement(long gameId) throws SQLException;
    List<Achievement> getAllUsersAchievement(long userId) throws SQLException;


}
