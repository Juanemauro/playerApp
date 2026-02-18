package com.example.players.infrastructure.rest.dto;

import java.util.List;

public record ListResponseDto<T>(
        List<T> data,
        long total
) {}