package ru.itis.DB.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegistrationForm {
    private String login;
    private String email;
    private String hashPassword;
}
