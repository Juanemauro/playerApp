package com.example.players.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "league")
@Data
public class LeagueEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "team_count")
    private Integer teamCount;

    @Column(name = "foundation_year")
    private Integer foundationYear;

    @Column(name = "category_count")
    private Integer categoryCount;

    @Column(name = "country")
    private String country;
}
