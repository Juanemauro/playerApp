package com.example.players.infrastructure.rest.dto;

public record TeamDto(
        Integer id,
        String name,
        Integer foundationYear,
        String country,
        Integer leagueId
) {}
