package ru.itis.DB.implementationRepository;

import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.models.Game;
import ru.itis.models.Genre;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class GameRepositoryJdbcImpl implements GameRepository {

    private DataSource dataSource;

    static final String SQL_INSERT_INTO_GAME = "INSERT INTO game (name, description, rating, price) VALUES (?, ?, 0, ?)";
    static final String SQL_FIND_ALL_GAMES = "SELECT id, name, description, rating, price FROM game";
    static final String SQL_SELECT_GAME_DATA_BY_ID = "SELECT id, name, description, rating, price FROM game WHERE id = ?";
    static final String SQL_FILTER_GAME_BY_RATING = "SELECT id, name, description, rating, price FROM game WHERE rating >= ?";
    static final String SQL_FIND_ALL_GENRES_OF_GAME = "SELECT public.genres.name FROM genres " +
                                                "JOIN game_genre on genres.id = game_genre.genre_id " +
                                                "JOIN public.game g on g.id = game_genre.game_id " +
                                                "WHERE game_id = ?";
    static final String SQL_FILTER_GAME_BY_GENRE = "SELECT g.id, g.name, g.description, g.rating, g.price " +
                                                    "FROM game g " +
                                                    "JOIN game_genre gg ON g.id = gg.game_id " +
                                                    "JOIN genres gen ON gg.genre_id = gen.id " +
                                                    "WHERE gen.name IN (%s) " +
                                                    "GROUP BY g.id, g.name, g.description, g.rating, g.price " +
                                                    "HAVING COUNT(DISTINCT gen.name) = ?";
    static final String SQL_SELECT_ALL_GENRES = "SELECT DISTINCT name FROM genres ORDER BY name";
    static final String SQL_UPDATE_RATING = "UPDATE game " +
                                            "SET rating = (" +
                                                "SELECT COALESCE(ROUND(AVG(f.mark)::numeric, 1), 0.0) " +
                                                "FROM feedback f " +
                                                "WHERE f.game_id = game.id" +
                                            ")";

    static final String SQL_DELETE = "DELETE FROM game WHERE id = ?";
    static final String SQL_FIND_GENRE_BY_ID = "SELECT id, name FROM genres WHERE id = ?";
    static final String SQL_FIND_GENRE_BY_NAME = "SELECT id, name FROM genres WHERE name = ?";
    static final String SQL_DELETE_GENRE_FROM_GAME = "DELETE FROM game_genre WHERE game_id = ? AND genre_id = ?";
    static final String SQL_INSERT_INTO_GENRE_TO_GAME = "INSERT INTO game_genre (game_id, genre_id) VALUES (?, ?)";

    public GameRepositoryJdbcImpl (DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Game> findAll() throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_ALL_GAMES)

        ) {
            List<Game> gameList = new ArrayList<>();
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                gameList.add(Game.builder()
                        .id(resultSet.getLong("id"))
                        .name(resultSet.getString("name"))
                        .description(resultSet.getString("description"))
                        .rating(resultSet.getFloat("rating"))
                        .price(resultSet.getFloat("price"))
                        .build());
            }
            return gameList;
        }catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public boolean genreExists(long genreId) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_GENRE_BY_ID)
        ) {

            preparedStatement.setLong(1, genreId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }

        }
    }

    @Override
    public Genre genreByName(String genreName) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_GENRE_BY_NAME)
        ) {

            preparedStatement.setString(1, genreName);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return genreBuilderFromResultSet(resultSet);
                } else {
                    return null;
                }
            }
        }
    }

    @Override
    public Optional<Genre> getGenreById(long id) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_GAME_DATA_BY_ID)
        ) {
            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    Genre genre = genreBuilderFromResultSet(resultSet);
                    return Optional.of(genre);
                }
            }
        }
        System.out.println("По такому id игры нет");
        return Optional.empty();
    }

    private Genre genreBuilderFromResultSet(ResultSet resultSet) throws SQLException {
        return Genre.builder()
                .id(resultSet.getLong("id"))
                .name(resultSet.getString("name"))
                .build();
    }

    public boolean addGenreToGame(long gameId, long genreId) throws SQLException{
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_INTO_GENRE_TO_GAME)
        ) {
            preparedStatement.setLong(1, gameId);
            preparedStatement.setLong(2, genreId);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public boolean removeGenreFromGame(long gameId, long genreId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_DELETE_GENRE_FROM_GAME)
        ) {
            preparedStatement.setLong(1, gameId);
            preparedStatement.setLong(2, genreId);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public Optional<Game> findById(long id) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_GAME_DATA_BY_ID)
        ) {
            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()){
                    Game game = gameBuilderFromResultSet(resultSet);
                    return Optional.of(game);
                }
            }
        }
        System.out.println("По такому id игры нет");
        return Optional.empty();
    }

    private Game gameBuilderFromResultSet(ResultSet resultSet) throws SQLException {
        return Game.builder()
                .id(resultSet.getLong("id"))
                .name(resultSet.getString("name"))
                .description(resultSet.getString("description"))
                .rating(resultSet.getFloat("rating"))
                .price(resultSet.getFloat("price"))
                .build();
    }

    @Override
    public List<String> findAllGenreOfGame(long gameId) throws SQLException {
        List<String> genreList = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FIND_ALL_GENRES_OF_GAME)
        ) {
            preparedStatement.setLong(1, gameId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                genreList.add(resultSet.getString("name"));
            }
            return genreList;
        }
    }

    @Override
    public List<Optional<Game>> filterGameByRating(int rating) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_FILTER_GAME_BY_RATING);
        ) {
            List<Optional<Game>> gameList = new ArrayList<>();
            preparedStatement.setInt(1, rating);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Game game = Game.builder()
                        .id(resultSet.getLong("id"))
                        .name(resultSet.getString("name"))
                        .description(resultSet.getString("description"))
                        .rating(resultSet.getFloat("rating"))
                        .price(resultSet.getFloat("price"))
                        .build();

                gameList.add(Optional.of(game));

            }
            return gameList;
        }
    }

    @Override
    public List<Game> filterGameByGenre(List<String> genreList) throws SQLException {
        if (genreList == null || genreList.isEmpty()) {
            return findAll();
        }

        try(
                Connection connection = dataSource.getConnection();
        ) {
            String placeholders = String.join(", ", Collections.nCopies(genreList.size(), "?"));
            String sql = String.format(SQL_FILTER_GAME_BY_GENRE, placeholders);

            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            for (int i = 0; i < genreList.size(); i++) {
                preparedStatement.setString(i + 1, genreList.get(i));
            }
            preparedStatement.setInt(genreList.size() + 1, genreList.size());

            List<Game> gameList = new ArrayList<>();
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Game game = Game.builder()
                        .id(resultSet.getLong("id"))
                        .name(resultSet.getString("name"))
                        .description(resultSet.getString("description"))
                        .rating(resultSet.getFloat("rating"))
                        .price(resultSet.getFloat("price"))
                        .build();
                gameList.add(game);
            }

            return gameList;
        } catch (SQLException e){
            throw new IllegalStateException(e);
        }
    }

    public List<String> getAllGenres() throws SQLException {
        List<String> genres = new ArrayList<>();
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_SELECT_ALL_GENRES)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                genres.add(resultSet.getString("name"));
            }
            return genres;
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Optional<Game> findByName(String name) throws SQLException {
        return Optional.empty();
    }

    @Override
    public boolean save(Game game) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT_INTO_GAME)
        ) {
            preparedStatement.setString(1, game.getName());
            preparedStatement.setString(2, game.getDescription());
            preparedStatement.setFloat(3, game.getPrice());

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }

    @Override
    public boolean updateRating() throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_UPDATE_RATING)
        ) {
            int rowsAffected = preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    @Override
    public boolean delete(long gameId) throws SQLException {
        try(
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SQL_DELETE)
        ) {
            preparedStatement.setLong(1, gameId);

            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;
        }
    }
}
