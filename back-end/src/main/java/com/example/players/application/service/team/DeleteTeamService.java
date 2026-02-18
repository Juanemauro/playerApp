package com.example.players.application.service.team;

import com.example.players.application.bo.TeamBORepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteTeamService {
    private final TeamBORepository teamBORepository;

    public void run(Integer id) {
        teamBORepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Team with id " + id + " not found"));
        teamBORepository.deleteById(id);
    }
}
