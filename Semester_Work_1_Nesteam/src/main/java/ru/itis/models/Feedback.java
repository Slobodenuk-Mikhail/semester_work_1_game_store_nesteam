package ru.itis.models;
import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Feedback {
    private long id;
    private long user_id;
    private long game_id;
    private String text;
    private short mark;
}
