package ru.itis.DB.interfaceRepository;

import ru.itis.models.Feedback;

import java.sql.SQLException;

public interface FeedbackRepository extends CrudRepository<Feedback>{
    boolean updateFeedback(Feedback feedback) throws SQLException;
    boolean feedbackExist(long userId, long gameId) throws SQLException;
    Feedback findByUserAndGame(long userId, long gameId) throws SQLException;

}
