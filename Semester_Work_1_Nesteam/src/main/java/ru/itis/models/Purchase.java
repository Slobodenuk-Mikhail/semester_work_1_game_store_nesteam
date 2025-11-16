package ru.itis.models;

import java.sql.Date;
import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Purchase {
    private long id;
    private long user_id;
    private long game_id;
    private Date date;
}
