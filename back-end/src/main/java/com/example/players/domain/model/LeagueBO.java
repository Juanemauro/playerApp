package com.example.players.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeagueBO {
    private Integer id;
    private String name;
    private Integer teamCount;
    private Integer foundationYear;
    private Integer categoryCount;
    private String country;
}
