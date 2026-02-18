package com.example.players.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "team")
@Data
public class TeamEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "foundation_year")
    private Integer foundationYear;

    @Column(name = "country")
    private String country;

    @Column(name = "id_league")
    private Integer leagueId;
}
