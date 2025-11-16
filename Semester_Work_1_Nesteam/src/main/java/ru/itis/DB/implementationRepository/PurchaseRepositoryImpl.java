package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.PurchaseRepository;
import ru.itis.models.Achievement;
import ru.itis.models.Purchase;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PurchaseRepositoryImpl implements PurchaseRepository {

    private DataSource dataSource;

    static final String SQL_INSERT = "INSERT INTO purchases (user_id, game_id) VALUES (?, ?)";
    static final String SQL_UPDATE_DATE = "UPDATE purchases SET date = ? WHERE id = ?";
    static final String SQL_DELETE = "DELETE FROM purchases WHERE id = ?";
    static final String SQL_GET_ALL = "SELECT id, user_id, game_id, date FROM purchases";
    static final String SQL_FIND_BY_ID = "SELECT id, user_id, game_id, date FROM purchases WHERE id = ?";
    static final String SQL_EXISTS_BY_USER_AND_GAME = "SELECT COUNT(*) FROM purchases WHERE user_id = ? AND game_id = ?";

    public PurchaseRepositoryImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean updateData(long id, Date date) {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_DATE)
        ) {
            preparedStatement.setDate(1, date);
            preparedStatement.setLong(2, id);
            int updateRows = preparedStatement.executeUpdate();
            System.out.println("Статус попытки обновить дату " + (updateRows > 0));
            return updateRows > 0;

        }catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean save(Purchase purchase) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT)
        ) {
            preparedStatement.setLong(1, purchase.getUser_id());
            preparedStatement.setLong(2, purchase.getGame_id());

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public List<Purchase> findAll() throws SQLException {
        List<Purchase> purchaseList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_GET_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                purchaseList.add(purchaseBuilderFromResultSet(resultSet));
            }
            return purchaseList;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean existsByUserAndGame(long userId, long gameId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_EXISTS_BY_USER_AND_GAME)
        ) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, gameId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
                return false;
            }
        }
    }

    private Purchase purchaseBuilderFromResultSet(ResultSet resultSet) throws SQLException{
        return Purchase.builder()
                .id(resultSet.getLong("id"))
                .user_id(resultSet.getLong("user_id"))
                .game_id(resultSet.getLong("game_id"))
                .date(resultSet.getDate("date"))
                .build();
    }

    @Override
    public Optional<Purchase> findById(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_BY_ID)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                Purchase purchase = purchaseBuilderFromResultSet(resultSet);
                return Optional.of(purchase);
            }
            return Optional.empty();

        } catch (SQLException e){
            throw new IllegalStateException(e);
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
}
