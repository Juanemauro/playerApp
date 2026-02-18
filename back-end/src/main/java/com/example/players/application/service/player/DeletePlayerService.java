package com.example.players.application.service.player;
import com.example.players.application.bo.PlayerBORepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeletePlayerService {
    private final PlayerBORepository playerBORepository;

    public void run(Integer playerId) {
        playerBORepository.findById(playerId).orElseThrow(() -> new EntityNotFoundException(
                "No se puede eliminar. El jugador con ID " + playerId + " no existe."));
        playerBORepository.deleteById(playerId);
    }
}
