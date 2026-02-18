package com.example.players.infrastructure.persistence;

import com.example.players.application.bo.LeagueBORepository;
import com.example.players.domain.model.LeagueBO;
import com.example.players.infrastructure.persistence.entity.LeagueEntity;
import com.example.players.infrastructure.persistence.mapper.LeagueEntityMapper;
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
public class LeagueRepositoryImpl implements LeagueBORepository {

    private final JpaLeagueRepository jpaRepository;
    private final LeagueEntityMapper leagueEntityMapper;

    @Override
    public Page<LeagueBO> findAll(Map<String, String> params) {
        Pageable pageable = buildPageable(params);
        Specification<LeagueEntity> specification = buildSpecification(params);
        Page<LeagueEntity> result = jpaRepository.findAll(specification, pageable);
        return result.map(leagueEntityMapper::toBO);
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

    private Specification<LeagueEntity> buildSpecification(Map<String, String> params) {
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

    private boolean entityHasAttribute(Root<LeagueEntity> entityRoot, String attributeName) {
        try {
            entityRoot.get(attributeName);
            return true;
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    private Predicate buildAttributePredicate(
            Root<LeagueEntity> entityRoot,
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
            Root<LeagueEntity> entityRoot,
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
    public Optional<LeagueBO> findById(Integer id) {
        return jpaRepository.findById(id).map(leagueEntityMapper::toBO);
    }

    @Override
    public Optional<LeagueBO> update(Integer id, LeagueBO leagueBO) {
        return jpaRepository.findById(id).map(existingEntity -> {
            existingEntity.setName(leagueBO.getName());
            existingEntity.setTeamCount(leagueBO.getTeamCount());
            existingEntity.setFoundationYear(leagueBO.getFoundationYear());
            existingEntity.setCategoryCount(leagueBO.getCategoryCount());
            existingEntity.setCountry(leagueBO.getCountry());
            
            LeagueEntity saved = jpaRepository.save(existingEntity);
            return leagueEntityMapper.toBO(saved);
        });
    }

    @Override
    public Optional<LeagueBO> create(LeagueBO league) {
        LeagueEntity entity = leagueEntityMapper.toEntity(league);
        LeagueEntity saved = jpaRepository.save(entity);
        return Optional.of(leagueEntityMapper.toBO(saved));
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
