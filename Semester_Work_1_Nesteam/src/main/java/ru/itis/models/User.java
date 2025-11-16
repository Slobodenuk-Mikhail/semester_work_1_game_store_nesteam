package ru.itis.models;

import lombok.*;

@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter

public class User {
    private long id;
    private int roleId;
    private String login;
    private String email;
    private String hashPassword;
    private double balance;
    private int level;
    private long avatarId;


    public User(String login, String email, String password) {
        this.login = login;
        this.email = email;
        this.hashPassword = password;
        this.roleId = 1;
        this.balance = 0.00;
        this.level = 0;
        this.avatarId = 0;
    }
}


