package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.FeedbackRepository;
import ru.itis.models.Feedback;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FeedbackRepositoryJdbcImpl implements FeedbackRepository {

    private DataSource dataSource;
    static final String SQL_INSERT_INTO_FEEDBACK = "INSERT INTO feedback (user_id, game_id, feedback_text, mark) VALUES (?, ?, ?, ?)";
    static final String SQL_FIND_BY_ID = "SELECT id, user_id, game_id, feedback_text, mark FROM feedback WHERE id = ?";
    static final String SQL_GET_ALL = "SELECT id, user_id, game_id, feedback_text, mark FROM feedback";
    static final String SQL_FIND_BY_USER_ID_AND_GAME_ID = "SELECT user_id, game_id, feedback_text, mark FROM feedback WHERE user_id = ? AND game_id = ?";
    static final String SQL_UPDATE_FEEDBACK = "UPDATE feedback SET feedback_text = ?, mark = ? WHERE user_id = ? AND game_id = ?";
    private final String SQL_DELETE = "DELETE FROM feedback WHERE id = ?";

    public FeedbackRepositoryJdbcImpl(DataSource dataSource){this.dataSource = dataSource;}

    @Override
    public boolean save(Feedback feedback) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_INTO_FEEDBACK)
        ) {
            preparedStatement.setLong(1, feedback.getUser_id());
            preparedStatement.setLong(2, feedback.getGame_id());
            preparedStatement.setString(3, feedback.getText());
            if (feedback.getMark() <= 5 && feedback.getMark() >= 1){
                preparedStatement.setInt(4, feedback.getMark());
            }
            else {
                System.out.println("Некорректная оценка");
                return false;
            }
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public boolean feedbackExist(long userId, long gameId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_USER_ID_AND_GAME_ID)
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

    @Override
    public boolean updateFeedback(Feedback feedback) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_FEEDBACK)
        ) {
            preparedStatement.setString(1, feedback.getText());
            preparedStatement.setShort(2, feedback.getMark());
            preparedStatement.setLong(3, feedback.getUser_id());
            preparedStatement.setLong(4, feedback.getGame_id());

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении отзыва: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public boolean delete(long feedbackId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_DELETE)
        ) {
            preparedStatement.setLong(1, feedbackId);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows == 1;
        }
    }

    @Override
    public List<Feedback> findAll() throws SQLException {
        List<Feedback> feedbackList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                feedbackList.add(feedbackBuilderFromResultSet(resultSet));
            }
            return feedbackList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Optional<Feedback> findById(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_ID)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Feedback feedback = feedbackBuilderFromResultSet(resultSet);
                return Optional.of(feedback);
            }
            return Optional.empty();

        } catch (SQLException e){
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Feedback findByUserAndGame(long userId, long gameId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_USER_ID_AND_GAME_ID)
        ) {

            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, gameId);


            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return feedbackBuilderFromResultSet(resultSet);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    private Feedback feedbackBuilderFromResultSet(ResultSet resultSet) throws SQLException {
        return Feedback.builder()
                .user_id(resultSet.getLong("user_id"))
                .game_id(resultSet.getLong("game_id"))
                .text(resultSet.getString("feedback_text"))
                .mark(resultSet.getShort("mark"))
                .build();
    }
}
