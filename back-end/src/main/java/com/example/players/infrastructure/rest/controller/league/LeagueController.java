package com.example.players.infrastructure.rest.controller.league;

import com.example.players.application.service.league.*;
import com.example.players.domain.model.LeagueBO;
import com.example.players.infrastructure.rest.dto.LeagueDto;
import com.example.players.infrastructure.rest.dto.LeagueRequestDto;
import com.example.players.infrastructure.rest.dto.ListResponseDto;
import com.example.players.infrastructure.rest.mapper.league.LeagueDtoMapper;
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
@RequestMapping("/api/leagues")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LeagueController {

    private final GetLeaguesService getLeaguesService;
    private final GetLeagueService getLeagueService;
    private final CreateLeagueService createLeagueService;
    private final UpdateLeagueService updateLeagueService;
    private final DeleteLeagueService deleteLeagueService;
    private final DeleteLeaguesService deleteLeaguesService;
    private final LeagueDtoMapper leagueDtoMapper;

    @GetMapping
    public ResponseEntity<ListResponseDto<LeagueDto>> getLeagues(
            @RequestParam Map<String, String> params
    ) {
        var result = getLeaguesService.run(params);

        var leagues = result.getContent()
                .stream()
                .map(leagueDtoMapper::toDto)
                .toList();

        return ResponseEntity.ok(
                new ListResponseDto<>(
                        leagues,
                        result.getTotalElements()
                )
        );
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtiene los datos de una liga")
    public ResponseEntity<LeagueDto> getLeague(@PathVariable Integer id) {
        return getLeagueService.run(id)
                .map(leagueDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("La liga con ID " + id + " no existe."));
    }

    @PostMapping
    @Operation(summary = "Crea una nueva liga")
    public ResponseEntity<LeagueDto> createLeague(@Valid @RequestBody LeagueRequestDto request) {
        LeagueBO newLeague = leagueDtoMapper.toBO(request);
        return createLeagueService.run(newLeague)
                .map(leagueDtoMapper::toDto)
                .map(dto -> ResponseEntity.status(HttpStatus.CREATED).body(dto))
                .orElseThrow(() -> new RuntimeException("Error inesperado al crear la liga"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Edita los datos de una liga")
    public ResponseEntity<LeagueDto> updateLeague(@PathVariable Integer id, @Valid @RequestBody LeagueRequestDto request) {
        LeagueBO leagueToUpdate = leagueDtoMapper.toBO(request);
        return updateLeagueService.run(id, leagueToUpdate)
                .map(leagueDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("No se pudo actualizar. La liga con ID " + id + " no existe."));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina una liga por ID")
    public ResponseEntity<Void> deleteLeague(@PathVariable Integer id) {
        deleteLeagueService.run(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/batch")
    @Operation(summary = "Elimina múltiples ligas por una lista de IDs")
    public ResponseEntity<Void> deleteMultipleLeagues(@RequestBody List<Integer> ids) {
        deleteLeaguesService.run(ids);
        return ResponseEntity.noContent().build();
    }
}
