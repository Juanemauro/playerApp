package com.example.players.infrastructure.persistence.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "player")
@Data
public class PlayerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "jersey_number")
    private Integer jerseyNumber;

    @Column(name = "country")
    private String country;

    @Column(name = "team_id")
    private Integer teamId;
}