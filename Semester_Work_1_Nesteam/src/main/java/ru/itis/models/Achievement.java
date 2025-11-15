package ru.itis.models;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Achievement {
    private long id;
    private long game_id;
    private String name;
    private int NumOfExperience;
}
