package com.example.players.application.service.player;
import com.example.players.application.bo.PlayerBORepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DeletePlayersService {
    private final PlayerBORepository playerBORepository;

    public void run(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("La lista de IDs no puede estar vacía.");
        }
        long existingCount = playerBORepository.countByIdIn(ids);
        if (existingCount != ids.size()) {
            throw new EntityNotFoundException(
                    "No se pueden eliminar los jugadores porque uno o más IDs no existen."
            );
        }
        playerBORepository.deleteAllById(ids);
    }
}
