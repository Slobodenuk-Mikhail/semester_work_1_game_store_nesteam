package ru.itis.services;

import ru.itis.DB.dto.RegistrationForm;
import ru.itis.models.User;

import java.sql.SQLException;
import java.util.List;

public interface RegistrationService {
    boolean registration(RegistrationForm form) throws SQLException;
    List<User> getAll() throws SQLException;
}
