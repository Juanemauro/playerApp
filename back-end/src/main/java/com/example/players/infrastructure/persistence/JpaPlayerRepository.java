package com.example.players.infrastructure.persistence;
import com.example.players.infrastructure.persistence.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaPlayerRepository extends JpaRepository<PlayerEntity, Integer>, JpaSpecificationExecutor<PlayerEntity> {
    long countByIdIn(List<Integer> ids);
}