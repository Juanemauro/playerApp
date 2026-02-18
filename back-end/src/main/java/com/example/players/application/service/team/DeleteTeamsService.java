package com.example.players.application.service.team;

import com.example.players.application.bo.TeamBORepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeleteTeamsService {

    private final TeamBORepository teamBORepository;

    @Transactional
    public void run(List<Integer> ids) {
        long count = teamBORepository.countByIdIn(ids);
        if (count != ids.size()) {
            throw new EntityNotFoundException("Some teams were not found");
        }
        teamBORepository.deleteAllById(ids);
    }
}
