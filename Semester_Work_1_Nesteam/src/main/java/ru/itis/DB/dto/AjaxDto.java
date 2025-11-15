package ru.itis.DB.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AjaxDto {
    private String name;
    private Float rating;
    private Float price;
}
