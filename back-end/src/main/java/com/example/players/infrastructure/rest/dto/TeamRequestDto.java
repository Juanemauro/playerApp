package com.example.players.infrastructure.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TeamRequestDto {
    @NotNull
    private String name;
    @NotNull
    private Integer foundationYear;
    @NotNull
    private String country;
    @NotNull
    private Integer leagueId;
}
