package com.example.players.application.service.league;

import com.example.players.application.bo.LeagueBORepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeleteLeaguesService {

    private final LeagueBORepository leagueBORepository;

    @Transactional
    public void run(List<Integer> ids) {
        long count = leagueBORepository.countByIdIn(ids);
        if (count != ids.size()) {
            throw new EntityNotFoundException("Some leagues were not found");
        }
        leagueBORepository.deleteAllById(ids);
    }
}
