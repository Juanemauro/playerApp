package com.example.players.application.service.team;

import com.example.players.application.bo.TeamBORepository;
import com.example.players.domain.model.TeamBO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GetTeamsService {
    private final TeamBORepository teamBORepository;

    public Page<TeamBO> run(Map<String, String> params) {
        return teamBORepository.findAll(params);
    }
}
