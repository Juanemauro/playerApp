package com.example.players.application.service.player;

import com.example.players.application.bo.PlayerBORepository;
import com.example.players.domain.model.PlayerBO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetPlayerService {
    private final PlayerBORepository playerBORepository;

    public Optional<PlayerBO> run(Integer playerId) {
        return playerBORepository.findById(playerId);
    }
}