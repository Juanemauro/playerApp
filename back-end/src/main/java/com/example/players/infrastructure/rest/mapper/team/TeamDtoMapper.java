package com.example.players.infrastructure.rest.mapper.team;

import com.example.players.domain.model.TeamBO;
import com.example.players.infrastructure.rest.dto.TeamDto;
import com.example.players.infrastructure.rest.dto.TeamRequestDto;
import org.springframework.stereotype.Component;

@Component
public class TeamDtoMapper {

    public TeamDto toDto(TeamBO bo) {
        if (bo == null) return null;
        return new TeamDto(
                bo.getId(),
                bo.getName(),
                bo.getFoundationYear(),
                bo.getCountry(),
                bo.getLeagueId()
        );
    }

    public TeamBO toBO(TeamRequestDto dto) {
        if (dto == null) return null;
        TeamBO bo = new TeamBO();
        bo.setName(dto.getName());
        bo.setFoundationYear(dto.getFoundationYear());
        bo.setCountry(dto.getCountry());
        bo.setLeagueId(dto.getLeagueId());
        return bo;
    }
}
