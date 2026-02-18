package com.example.players.application.service.league;

import com.example.players.application.bo.LeagueBORepository;
import com.example.players.domain.model.LeagueBO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UpdateLeagueService {
    private final LeagueBORepository leagueBORepository;

    public Optional<LeagueBO> run(Integer id, LeagueBO leagueBO) {
        return leagueBORepository.update(id, leagueBO);
    }
}
