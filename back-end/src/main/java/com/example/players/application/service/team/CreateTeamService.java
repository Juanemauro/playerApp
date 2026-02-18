package com.example.players.application.service.team;

import com.example.players.application.bo.TeamBORepository;
import com.example.players.domain.model.TeamBO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CreateTeamService {
    private final TeamBORepository teamBORepository;

    public Optional<TeamBO> run(TeamBO teamBO) {
        return teamBORepository.create(teamBO);
    }
}
