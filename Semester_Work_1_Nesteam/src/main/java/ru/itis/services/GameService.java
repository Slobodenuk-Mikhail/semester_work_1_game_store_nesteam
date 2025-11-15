package ru.itis.services;

import ru.itis.DB.dto.GameFilterDto;
import ru.itis.models.Game;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface GameService {

    List<Game> getAllGames() throws SQLException;
    Optional<Game> getGameById(long id) throws SQLException;
    List<String> getAllGenres() throws SQLException;
    List<String> getGameGenres(long gameId) throws SQLException;
    List<Game> filterGamesByRating(int rating) throws SQLException;
    List<Game> filterGamesByGenre(List<String> genreList) throws SQLException;
    List<Game> filterGames(GameFilterDto filterDto) throws SQLException;
    Optional<Game> findGameByName(String name) throws SQLException;
    boolean addGame(Game game) throws SQLException;
    int getGamesCount() throws SQLException;
}
