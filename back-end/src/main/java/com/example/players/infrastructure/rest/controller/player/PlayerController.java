package com.example.players.infrastructure.rest.controller.player;
import com.example.players.application.service.player.*;
import com.example.players.domain.model.PlayerBO;
import com.example.players.infrastructure.rest.dto.ListResponseDto;
import com.example.players.infrastructure.rest.dto.PlayerDto;
import com.example.players.infrastructure.rest.dto.PlayerRequestDto;
import com.example.players.infrastructure.rest.mapper.player.PlayerDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PlayerController {
    private final GetPlayersService getPlayersService;
    private final GetPlayerService getPlayerService;
    private final CreatePlayerService createPlayerService;
    private final UpdatePlayerService updatePlayerService;
    private final DeletePlayerService deletePlayerService;
    private final DeletePlayersService deletePlayersService;
    private final PlayerDtoMapper playerDtoMapper;

//    @GetMapping
//    @Operation(summary = "Obtiene el listado de todos los jugadores")
//    public ResponseEntity<ListResponseDto<PlayerDto>> getPlayers() {
//        // var response = getPlayersService.run().stream().map(playerDtoMapper::toDto).toList();
//        // cambio para react-admin
//        var players = getPlayersService.run()
//                .stream()
//                .map(playerDtoMapper::toDto)
//                .toList();
//
//        var response = new ListResponseDto<>(
//                players,
//                players.size()
//        );
//
//        return ResponseEntity.ok(response);
//    }

    // agrega filtros, sort, order y paginado dinámicos
    @GetMapping
    public ResponseEntity<ListResponseDto<PlayerDto>> getPlayers(
            @RequestParam Map<String, String> params
    ) {

        var result = getPlayersService.run(params);

        var players = result.getContent()
                .stream()
                .map(playerDtoMapper::toDto)
                .toList();

        return ResponseEntity.ok(
                new ListResponseDto<>(
                        players,
                        result.getTotalElements()
                )
        );
    }


    @GetMapping("/{playerId}")
    @Operation(summary = "Obtiene los datos de un jugador")
    public ResponseEntity<PlayerDto> getPlayer(@PathVariable Integer playerId) {
        return getPlayerService.run(playerId)
                .map(playerDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("El jugador con ID " + playerId + " no existe."));
    }

    @PostMapping
    @Operation(summary = "Crea un nuevo jugador")
    public ResponseEntity<PlayerDto> createPlayer(@Valid @RequestBody PlayerRequestDto request) {
        PlayerBO newPlayer = playerDtoMapper.toBO(request);
        return createPlayerService.run(newPlayer)
                .map(playerDtoMapper::toDto)
                .map(dto -> ResponseEntity.status(HttpStatus.CREATED).body(dto))
                .orElseThrow(() -> new RuntimeException("Error inesperado al crear el jugador"));
    }

    @PutMapping("/{playerId}")
    @Operation(summary = "Edita los datos de un jugador")
    public ResponseEntity<PlayerDto> updatePlayer(@PathVariable Integer playerId, @Valid @RequestBody PlayerRequestDto playerDto) {
        PlayerBO playerToUpdate = playerDtoMapper.toBO(playerDto);
        return updatePlayerService.run(playerId, playerToUpdate)
                .map(playerDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("No se pudo actualizar. El jugador con ID " + playerId + " no existe."));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un jugador por ID")
    public ResponseEntity<Void> deletePlayer(@PathVariable Integer id) {
        deletePlayerService.run(id);
//        return ResponseEntity.ok("El jugador con id " + id + " ha sido eliminado");
        // cambio para react-admin
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/batch")
    @Operation(summary = "Elimina múltiples jugadores por una lista de IDs")
    public ResponseEntity<Void> deleteMultiplePlayers(@RequestBody List<Integer> ids) {
        deletePlayersService.run(ids);
        // cambio para react-admin
        return ResponseEntity.noContent().build();
    }
}
