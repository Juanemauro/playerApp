package com.example.players.infrastructure.persistence.mapper;

import com.example.players.domain.model.LeagueBO;
import com.example.players.infrastructure.persistence.entity.LeagueEntity;
import org.springframework.stereotype.Component;

@Component
public class LeagueEntityMapper {

    public LeagueBO toBO(LeagueEntity entity) {
        if (entity == null) return null;
        return new LeagueBO(
                entity.getId(),
                entity.getName(),
                entity.getTeamCount(),
                entity.getFoundationYear(),
                entity.getCategoryCount(),
                entity.getCountry()
        );
    }

    public LeagueEntity toEntity(LeagueBO bo) {
        if (bo == null) return null;
        LeagueEntity entity = new LeagueEntity();
        entity.setId(bo.getId());
        entity.setName(bo.getName());
        entity.setTeamCount(bo.getTeamCount());
        entity.setFoundationYear(bo.getFoundationYear());
        entity.setCategoryCount(bo.getCategoryCount());
        entity.setCountry(bo.getCountry());
        return entity;
    }
}
