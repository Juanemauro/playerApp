package com.example.players.infrastructure.persistence;

import com.example.players.application.bo.TeamBORepository;
import com.example.players.domain.model.TeamBO;
import com.example.players.infrastructure.persistence.entity.TeamEntity;
import com.example.players.infrastructure.persistence.mapper.TeamEntityMapper;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class TeamRepositoryImpl implements TeamBORepository {

    private final JpaTeamRepository jpaRepository;
    private final TeamEntityMapper teamEntityMapper;

    @Override
    public Page<TeamBO> findAll(Map<String, String> params) {
        Pageable pageable = buildPageable(params);
        Specification<TeamEntity> specification = buildSpecification(params);
        Page<TeamEntity> result = jpaRepository.findAll(specification, pageable);
        return result.map(teamEntityMapper::toBO);
    }

    private Pageable buildPageable(Map<String, String> params) {
        int page = Integer.parseInt(params.getOrDefault("page", "1")) - 1;
        int size = Integer.parseInt(params.getOrDefault("limit", "10"));
        String sortField = params.getOrDefault("sort", "id");
        String order = params.getOrDefault("order", "ASC");
        Sort.Direction direction = order.equalsIgnoreCase("DESC")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;
        return PageRequest.of(page, size, Sort.by(direction, sortField));
    }

    private Specification<TeamEntity> buildSpecification(Map<String, String> params) {
        Set<String> RESERVED_PARAMS = Set.of("page", "limit", "sort", "order");
        return (entityRoot, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> filterPredicates = new ArrayList<>();
            for (Map.Entry<String, String> paramEntry : params.entrySet()) {
                String paramName = paramEntry.getKey();
                String paramValue = paramEntry.getValue();

                if (RESERVED_PARAMS.contains(paramName)) continue;

                if (paramName.equals("q")) {
                    filterPredicates.add(buildGlobalSearchPredicate(entityRoot, criteriaBuilder, paramValue));
                    continue;
                }

                if (!entityHasAttribute(entityRoot, paramName)) continue;
                filterPredicates.add(buildAttributePredicate(entityRoot, criteriaBuilder, paramName, paramValue));
            }
            return criteriaBuilder.and(filterPredicates.toArray(new Predicate[0]));
        };
    }

    private boolean entityHasAttribute(Root<TeamEntity> entityRoot, String attributeName) {
        try {
            entityRoot.get(attributeName);
            return true;
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    private Predicate buildAttributePredicate(
            Root<TeamEntity> entityRoot,
            CriteriaBuilder criteriaBuilder,
            String attributeName,
            String attributeValue
    ) {
        Class<?> attributeType = entityRoot.get(attributeName).getJavaType();
        if (Number.class.isAssignableFrom(attributeType)) {
            return criteriaBuilder.equal(
                    entityRoot.get(attributeName),
                    Integer.valueOf(attributeValue)
            );
        }
        return criteriaBuilder.like(
                criteriaBuilder.lower(entityRoot.get(attributeName)),
                "%" + attributeValue.toLowerCase() + "%"
        );
    }

    private Predicate buildGlobalSearchPredicate(
            Root<TeamEntity> entityRoot,
            CriteriaBuilder criteriaBuilder,
            String searchValue
    ) {
        String normalizedSearch = "%" + searchValue.toLowerCase() + "%";
        List<Predicate> orPredicates = new ArrayList<>();
        entityRoot.getModel().getAttributes().forEach(attribute -> {
            String attributeName = attribute.getName();
            Class<?> attributeType = attribute.getJavaType();
            if (String.class.equals(attributeType)) {
                orPredicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(entityRoot.get(attributeName)),
                                normalizedSearch
                        )
                );

            } else if (Number.class.isAssignableFrom(attributeType)) {
                orPredicates.add(
                        criteriaBuilder.like(
                                criteriaBuilder.lower(criteriaBuilder.toString(entityRoot.get(attributeName))),
                                normalizedSearch
                        )
                );
            }
        });
        return criteriaBuilder.or(orPredicates.toArray(new Predicate[0]));
    }

    @Override
    public Optional<TeamBO> findById(Integer id) {
        return jpaRepository.findById(id).map(teamEntityMapper::toBO);
    }

    @Override
    public Optional<TeamBO> update(Integer id, TeamBO teamBO) {
        return jpaRepository.findById(id).map(existingEntity -> {
            existingEntity.setName(teamBO.getName());
            existingEntity.setFoundationYear(teamBO.getFoundationYear());
            existingEntity.setCountry(teamBO.getCountry());
            existingEntity.setLeagueId(teamBO.getLeagueId());
            
            TeamEntity saved = jpaRepository.save(existingEntity);
            return teamEntityMapper.toBO(saved);
        });
    }

    @Override
    public Optional<TeamBO> create(TeamBO team) {
        TeamEntity entity = teamEntityMapper.toEntity(team);
        TeamEntity saved = jpaRepository.save(entity);
        return Optional.of(teamEntityMapper.toBO(saved));
    }

    @Override
    public void deleteById(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<Integer> ids) {
        jpaRepository.deleteAllByIdInBatch(ids);
    }

    @Override
    public long countByIdIn(List<Integer> ids) {
        return jpaRepository.countByIdIn(ids);
    }
}
