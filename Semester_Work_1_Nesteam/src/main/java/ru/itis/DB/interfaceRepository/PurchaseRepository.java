package ru.itis.DB.interfaceRepository;

import ru.itis.models.Purchase;

import java.sql.SQLException;

public interface PurchaseRepository extends CrudRepository<Purchase> {
    boolean addNewPurchase(Purchase purchase) throws SQLException;
    boolean deletePurchase(long id) throws SQLException;
}
