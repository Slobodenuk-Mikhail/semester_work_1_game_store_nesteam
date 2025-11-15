package ru.itis.models;

import lombok.*;

@Data
@Builder
public class Game {
    private Long id;
    private String name;
    private String description;
    private float rating;
    private Float price;
}
