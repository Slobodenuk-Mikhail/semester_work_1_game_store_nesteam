package ru.itis.services;

import ru.itis.DB.interfaceRepository.GameRepository;
import ru.itis.DB.dto.GameFilterDto;
import ru.itis.models.Game;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class GameServiceImpl implements GameService {

    private GameRepository gameRepository;

    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public List<Game> getAllGames() throws SQLException {
        return gameRepository.findAll();
    }

    @Override
    public Optional<Game> getGameById(long id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID игры должен быть положительным числом");
        }

        return gameRepository.findById(id);
    }

    @Override
    public List<String> getAllGenres() throws SQLException {
        return gameRepository.getAllGenres();
    }

    @Override
    public List<String> getGameGenres(long gameId) throws SQLException {
        if (gameId <= 0) {
            throw new IllegalArgumentException("ID игры должен быть положительным числом");
        }

        return gameRepository.findAllGenreOfGame(gameId);
    }

    @Override
    public List<Game> filterGamesByRating(int rating) throws SQLException {
        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Рейтинг должен быть в диапазоне от 0 до 10");
        }

        List<Optional<Game>> optionalGames = gameRepository.filterGameByRating(rating);

        // Преобразуем List<Optional<Game>> в List<Game>, отфильтровывая пустые Optional
        return optionalGames.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
    }

    @Override
    public List<Game> filterGamesByGenre(List<String> genreList) throws SQLException {
        if (genreList == null || genreList.isEmpty()) {
            return getAllGames();
        }

        for (String genre : genreList) {
            if (genre == null || genre.trim().isEmpty()) {
                throw new IllegalArgumentException("Название жанра не может быть пустым");
            }
        }

        return gameRepository.filterGameByGenre(genreList);
    }

    @Override
    public List<Game> filterGames(GameFilterDto filterDto) throws SQLException {
        if (filterDto == null) {
            throw new IllegalArgumentException("DTO фильтра не может быть null");
        }

        if (!filterDto.isFiltered()) {
            return getAllGames();
        }

        if (filterDto.getGenres() == null || filterDto.getGenres().isEmpty()) {
            return getAllGames();
        }

        return filterGamesByGenre(filterDto.getGenres());
    }

    @Override
    public Optional<Game> findGameByName(String name) throws SQLException {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название игры не может быть пустым");
        }

        return gameRepository.findByName(name);
    }

    @Override
    public boolean addGame(Game game) throws SQLException {
        if (game == null) {
            throw new IllegalArgumentException("Объект игры не может быть null");
        }

        if (game.getName() == null || game.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Название игры не может быть пустым");
        }

        if (game.getPrice() < 0) {
            throw new IllegalArgumentException("Цена игры не может быть отрицательной");
        }

        return gameRepository.save(game);
    }

    @Override
    public int getGamesCount() throws SQLException {
        return getAllGames().size();
    }
}
