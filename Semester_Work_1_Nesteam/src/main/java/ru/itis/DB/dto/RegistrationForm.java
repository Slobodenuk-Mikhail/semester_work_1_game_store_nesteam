package ru.itis.DB.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class RegistrationForm {
    private String login;
    private String email;
    private String hashPassword;
}
