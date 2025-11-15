package ru.itis.DB.interfaceRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {
    List<T> findAll() throws SQLException;
    Optional<T> findById(long id) throws SQLException;
    boolean delete(long id) throws SQLException;
    boolean save(T object) throws SQLException;
}
