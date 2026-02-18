package com.example.players.application.service.league;

import com.example.players.application.bo.LeagueBORepository;
import com.example.players.domain.model.LeagueBO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GetLeaguesService {
    private final LeagueBORepository leagueBORepository;

    public Page<LeagueBO> run(Map<String, String> params) {
        return leagueBORepository.findAll(params);
    }
}
