package com.example.players.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeamBO {
    private Integer id;
    private String name;
    private Integer foundationYear;
    private String country;
    private Integer leagueId;
}
