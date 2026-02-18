package com.example.players.infrastructure.rest.mapper.league;

import com.example.players.domain.model.LeagueBO;
import com.example.players.infrastructure.rest.dto.LeagueDto;
import com.example.players.infrastructure.rest.dto.LeagueRequestDto;
import org.springframework.stereotype.Component;

@Component
public class LeagueDtoMapper {

    public LeagueDto toDto(LeagueBO bo) {
        if (bo == null) return null;
        return new LeagueDto(
                bo.getId(),
                bo.getName(),
                bo.getTeamCount(),
                bo.getFoundationYear(),
                bo.getCategoryCount(),
                bo.getCountry()
        );
    }

    public LeagueBO toBO(LeagueRequestDto dto) {
        if (dto == null) return null;
        LeagueBO bo = new LeagueBO();
        bo.setName(dto.getName());
        bo.setTeamCount(dto.getTeamCount());
        bo.setFoundationYear(dto.getFoundationYear());
        bo.setCategoryCount(dto.getCategoryCount());
        bo.setCountry(dto.getCountry());
        return bo;
    }
}
