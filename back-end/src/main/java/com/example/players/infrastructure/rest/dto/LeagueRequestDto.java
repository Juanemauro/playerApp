package com.example.players.infrastructure.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LeagueRequestDto {
    @NotNull
    private String name;
    @NotNull
    private Integer teamCount;
    @NotNull
    private Integer foundationYear;
    @NotNull
    private Integer categoryCount;
    @NotNull
    private String country;
}
