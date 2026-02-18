package com.example.players.application.bo;
import com.example.players.domain.model.PlayerBO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface PlayerBORepository {
//    List<PlayerBO> findAll();
    Page<PlayerBO> findAll(Map<String, String> params);
    Optional<PlayerBO> findById(Integer playerId);
    Optional<PlayerBO> update(Integer playerId, PlayerBO playerBO);
    Optional<PlayerBO> create(PlayerBO player);
    void deleteById(Integer id);
    void deleteAllById(List<Integer> ids);
    long countByIdIn(List<Integer> ids);
}
