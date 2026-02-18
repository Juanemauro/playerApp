package com.example.players.application.service.league;

import com.example.players.application.bo.LeagueBORepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteLeagueService {
    private final LeagueBORepository leagueBORepository;

    public void run(Integer id) {
        leagueBORepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("League with id " + id + " not found"));
        leagueBORepository.deleteById(id);
    }
}
