package ru.itis.DB.interfaceRepository;

import ru.itis.models.Game;
import ru.itis.models.Genre;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface GameRepository extends CrudRepository<Game> {
    List<Optional<Game>> filterGameByRating(int rating) throws SQLException;
    Optional<Game> findByName(String name) throws SQLException;
    List<String> findAllGenre(long gameId) throws SQLException;
    List<String> getAllGenres() throws SQLException;
    List<Game> filterGameByGenre(List<String> genreList) throws SQLException;
    boolean updateRating() throws SQLException;

}
