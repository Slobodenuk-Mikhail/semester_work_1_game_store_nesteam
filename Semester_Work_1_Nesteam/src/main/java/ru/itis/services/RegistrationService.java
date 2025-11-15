package ru.itis.services;

import ru.itis.DB.dto.RegistrationForm;

import java.sql.SQLException;

public interface RegistrationService {
    boolean registration(RegistrationForm form) throws SQLException;
}
