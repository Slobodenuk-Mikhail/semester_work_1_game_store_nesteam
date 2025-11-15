package ru.itis.models;

import lombok.*;

@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class User {
    private long id;
    private int roleId;
    private String login;
    private String email;
    private String hashPassword;
    private double balance;
    private int level;


    public User(String login, String email, String password) {
        this.login = login;
        this.email = email;
        this.hashPassword = password;
        this.roleId = 1;
        this.balance = 0.00;
        this.level = 0;
    }
}


