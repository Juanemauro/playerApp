package com.example.players.infrastructure.persistence.mapper;

import com.example.players.domain.model.TeamBO;
import com.example.players.infrastructure.persistence.entity.TeamEntity;
import org.springframework.stereotype.Component;

@Component
public class TeamEntityMapper {

    public TeamBO toBO(TeamEntity entity) {
        if (entity == null) return null;
        return new TeamBO(
                entity.getId(),
                entity.getName(),
                entity.getFoundationYear(),
                entity.getCountry(),
                entity.getLeagueId()
        );
    }

    public TeamEntity toEntity(TeamBO bo) {
        if (bo == null) return null;
        TeamEntity entity = new TeamEntity();
        entity.setId(bo.getId());
        entity.setName(bo.getName());
        entity.setFoundationYear(bo.getFoundationYear());
        entity.setCountry(bo.getCountry());
        entity.setLeagueId(bo.getLeagueId());
        return entity;
    }
}
