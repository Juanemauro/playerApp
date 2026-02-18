package com.example.players.application.bo;

import com.example.players.domain.model.TeamBO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TeamBORepository {
    Page<TeamBO> findAll(Map<String, String> params);
    Optional<TeamBO> findById(Integer id);
    Optional<TeamBO> update(Integer id, TeamBO teamBO);
    Optional<TeamBO> create(TeamBO team);
    void deleteById(Integer id);
    void deleteAllById(List<Integer> ids);
    long countByIdIn(List<Integer> ids);
}
