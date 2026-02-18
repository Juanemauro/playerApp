package com.example.players.application.service.player;
import com.example.players.application.bo.PlayerBORepository;
import com.example.players.domain.model.PlayerBO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GetPlayersService {
    private final PlayerBORepository playerBORepository;

//    public List<PlayerBO> run() {
//        return playerBORepository.findAll();
//    }
    public Page<PlayerBO> run(Map<String, String> params) {
        return playerBORepository.findAll(params);
    }
}

