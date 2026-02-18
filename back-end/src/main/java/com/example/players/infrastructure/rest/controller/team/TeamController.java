package com.example.players.infrastructure.rest.controller.team;

import com.example.players.application.service.team.*;
import com.example.players.domain.model.TeamBO;
import com.example.players.infrastructure.rest.dto.ListResponseDto;
import com.example.players.infrastructure.rest.dto.TeamDto;
import com.example.players.infrastructure.rest.dto.TeamRequestDto;
import com.example.players.infrastructure.rest.mapper.team.TeamDtoMapper;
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
@RequestMapping("/api/teams")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class TeamController {

    private final GetTeamsService getTeamsService;
    private final GetTeamService getTeamService;
    private final CreateTeamService createTeamService;
    private final UpdateTeamService updateTeamService;
    private final DeleteTeamService deleteTeamService;
    private final DeleteTeamsService deleteTeamsService;
    private final TeamDtoMapper teamDtoMapper;

    @GetMapping
    public ResponseEntity<ListResponseDto<TeamDto>> getTeams(
            @RequestParam Map<String, String> params
    ) {
        var result = getTeamsService.run(params);

        var teams = result.getContent()
                .stream()
                .map(teamDtoMapper::toDto)
                .toList();

        return ResponseEntity.ok(
                new ListResponseDto<>(
                        teams,
                        result.getTotalElements()
                )
        );
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtiene los datos de un equipo")
    public ResponseEntity<TeamDto> getTeam(@PathVariable Integer id) {
        return getTeamService.run(id)
                .map(teamDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("El equipo con ID " + id + " no existe."));
    }

    @PostMapping
    @Operation(summary = "Crea un nuevo equipo")
    public ResponseEntity<TeamDto> createTeam(@Valid @RequestBody TeamRequestDto request) {
        TeamBO newTeam = teamDtoMapper.toBO(request);
        return createTeamService.run(newTeam)
                .map(teamDtoMapper::toDto)
                .map(dto -> ResponseEntity.status(HttpStatus.CREATED).body(dto))
                .orElseThrow(() -> new RuntimeException("Error inesperado al crear el equipo"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Edita los datos de un equipo")
    public ResponseEntity<TeamDto> updateTeam(@PathVariable Integer id, @Valid @RequestBody TeamRequestDto request) {
        TeamBO teamToUpdate = teamDtoMapper.toBO(request);
        return updateTeamService.run(id, teamToUpdate)
                .map(teamDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EntityNotFoundException("No se pudo actualizar. El equipo con ID " + id + " no existe."));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un equipo por ID")
    public ResponseEntity<Void> deleteTeam(@PathVariable Integer id) {
        deleteTeamService.run(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/batch")
    @Operation(summary = "Elimina múltiples equipos por una lista de IDs")
    public ResponseEntity<Void> deleteMultipleTeams(@RequestBody List<Integer> ids) {
        deleteTeamsService.run(ids);
        return ResponseEntity.noContent().build();
    }
}
