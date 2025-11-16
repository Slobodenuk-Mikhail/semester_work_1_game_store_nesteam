package ru.itis.DB.interfaceRepository;

import ru.itis.models.Purchase;

import java.sql.Date;
import java.sql.SQLException;

public interface PurchaseRepository extends CrudRepository<Purchase> {
    boolean updateData(long id, Date date);
    boolean existsByUserAndGame(long userId, long gameId) throws SQLException;

}
