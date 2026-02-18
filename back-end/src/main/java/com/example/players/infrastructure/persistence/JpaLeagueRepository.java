package com.example.players.infrastructure.persistence;

import com.example.players.infrastructure.persistence.entity.LeagueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaLeagueRepository extends JpaRepository<LeagueEntity, Integer>, JpaSpecificationExecutor<LeagueEntity> {
    long countByIdIn(List<Integer> ids);
}
