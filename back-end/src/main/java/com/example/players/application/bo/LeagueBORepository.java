package com.example.players.application.bo;

import com.example.players.domain.model.LeagueBO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface LeagueBORepository {
    Page<LeagueBO> findAll(Map<String, String> params);
    Optional<LeagueBO> findById(Integer id);
    Optional<LeagueBO> update(Integer id, LeagueBO leagueBO);
    Optional<LeagueBO> create(LeagueBO league);
    void deleteById(Integer id);
    void deleteAllById(List<Integer> ids);
    long countByIdIn(List<Integer> ids);
}
