package com.example.players.infrastructure.rest.mapper.player;
import com.example.players.domain.model.PlayerBO;
import com.example.players.infrastructure.rest.dto.PlayerDto;
import com.example.players.infrastructure.rest.dto.PlayerRequestDto;
import org.springframework.stereotype.Component;

@Component
public class PlayerDtoMapper {
    public PlayerDto toDto(PlayerBO bo) {
        if (bo == null) return null;
        return new PlayerDto(
                bo.getId(),
                bo.getFirstName(),
                bo.getLastName(),
                bo.getJerseyNumber(),
                bo.getCountry(),
                bo.getTeamId()
        );
    }

    public PlayerBO toBO(PlayerRequestDto dto) {
        PlayerBO bo = new PlayerBO();
        bo.setFirstName(dto.getFirstName());
        bo.setLastName(dto.getLastName());
        bo.setJerseyNumber(dto.getJerseyNumber());
        bo.setCountry(dto.getCountry());
        bo.setTeamId(dto.getTeamId());
        return bo;
    }
}
