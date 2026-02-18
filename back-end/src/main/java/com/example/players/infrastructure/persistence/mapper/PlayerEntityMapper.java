package com.example.players.infrastructure.persistence.mapper;
import com.example.players.domain.model.PlayerBO;
import com.example.players.infrastructure.persistence.entity.PlayerEntity;
import org.springframework.stereotype.Component;

@Component
public class PlayerEntityMapper {
    public PlayerBO toBO(PlayerEntity entity) {
        return new PlayerBO(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getJerseyNumber(),
                entity.getCountry(),
                entity.getTeamId()
        );
    }

    public PlayerEntity toPlayerEntity(PlayerBO playerBO) {
        PlayerEntity entity = new PlayerEntity();
        entity.setId(playerBO.getId());
        entity.setFirstName(playerBO.getFirstName());
        entity.setLastName(playerBO.getLastName());
        entity.setJerseyNumber(playerBO.getJerseyNumber());
        entity.setCountry(playerBO.getCountry());
        entity.setTeamId(playerBO.getTeamId());
        return entity;
    }
}
