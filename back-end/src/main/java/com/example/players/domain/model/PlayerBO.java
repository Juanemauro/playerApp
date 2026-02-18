package com.example.players.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerBO {
    private Integer id;
    private String firstName;
    private String lastName;
    private Integer jerseyNumber;
    private String country;
    private Integer teamId;
}
