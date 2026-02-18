package com.example.players.infrastructure.rest.dto;

public record LeagueDto(
        Integer id,
        String name,
        Integer teamCount,
        Integer foundationYear,
        Integer categoryCount,
        String country
) {}
