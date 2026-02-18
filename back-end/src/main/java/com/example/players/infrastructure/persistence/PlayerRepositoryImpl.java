package com.example.players.infrastructure.persistence;

import com.example.players.application.bo.PlayerBORepository;
import com.example.players.domain.model.PlayerBO;
import com.example.players.infrastructure.persistence.entity.PlayerEntity;
import com.example.players.infrastructure.persistence.mapper.PlayerEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import jakarta.persistence.criteria.Predicate;

import java.util.*;

import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;

@Component
@RequiredArgsConstructor
public class PlayerRepositoryImpl implements PlayerBORepository {

    private final JpaPlayerRepository jpaRepository;
    private final PlayerEntityMapper playerEntityMapper;

//    @Override
//    public Page<PlayerBO> findAll(Map<String, String> params) {
//
//        int page = Integer.parseInt(params.getOrDefault("_page", "1")) - 1;
//        int size = Integer.parseInt(params.getOrDefault("_limit", "10"));
//        String sort = params.getOrDefault("_sort", "id");
//        String order = params.getOrDefault("_order", "ASC");
//
//        List<String> allowedFields = List.of(
//                "id",
//                "firstName",
//                "lastName",
//                "jerseyNumber",
//                "country",
//                "teamId"
//        );
//
//        Specification<PlayerEntity> spec = (root, query, cb) -> {
//
//            List<Predicate> predicates = new ArrayList<>();
//
//            for (Map.Entry<String, String> entry : params.entrySet()) {
//
//                String key = entry.getKey();
//                String value = entry.getValue();
//
//                if (key.startsWith("_")) continue;
//
//                // 🔹 BÚSQUEDA GLOBAL (q)
//                if (key.equals("q")) {
//
//                    String likeValue = "%" + value.toLowerCase() + "%";
//
//                    Predicate p1 = cb.like(cb.lower(root.get("firstName")), likeValue);
//                    Predicate p2 = cb.like(cb.lower(root.get("lastName")), likeValue);
//                    Predicate p3 = cb.like(cb.lower(root.get("country")), likeValue);
//
//                    // jerseyNumber casteado a string
////                    Predicate p4 = cb.like(
////                            cb.function("CAST", String.class, root.get("jerseyNumber")),
////                            likeValue
////                    );
//
//                    Predicate p4 = cb.like(
//                            cb.lower(cb.toString(root.get("jerseyNumber"))),
//                            likeValue
//                    );
//
//                    predicates.add(cb.or(p1, p2, p3, p4));
//                    continue;
//                }
//
//                if (!allowedFields.contains(key)) continue;
//
//                if (key.equals("id")
//                        || key.equals("jerseyNumber")
//                        || key.equals("teamId")) {
//
//                    predicates.add(cb.equal(root.get(key), Integer.valueOf(value)));
//
//                } else {
//
//                    predicates.add(
//                            cb.like(
//                                    cb.lower(root.get(key)),
//                                    "%" + value.toLowerCase() + "%"
//                            )
//                    );
//                }
//            }
//
//            return cb.and(predicates.toArray(new Predicate[0]));
//        };
//
//        Sort.Direction direction = order.equalsIgnoreCase("DESC")
//                ? Sort.Direction.DESC
//                : Sort.Direction.ASC;
//
//        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
//
//        Page<PlayerEntity> result = jpaRepository.findAll(spec, pageable);
//
//        return result.map(playerEntityMapper::toBO);
//    }
    @Override
    public Page<PlayerBO> findAll(Map<String, String> params) {
        Pageable pageable = buildPageable(params);
        Specification<PlayerEntity> specification = buildSpecification(params);
        Page<PlayerEntity> result = jpaRepository.findAll(specification, pageable);
        return result.map(playerEntityMapper::toBO);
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

    private Specification<PlayerEntity> buildSpecification(Map<String, String> params) {
        Set<String> RESERVED_PARAMS = Set.of("page", "limit", "sort", "order");
        return (entityRoot, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> filterPredicates = new ArrayList<>();
            for (Map.Entry<String, String> paramEntry : params.entrySet()) {
                String paramName = paramEntry.getKey();
                String paramValue = paramEntry.getValue();
                // Ignorar parámetros técnicos (_page, _limit, etc.)
                if (RESERVED_PARAMS.contains(paramName)) continue;
                // Búsqueda global
                if (paramName.equals("q")) {
                    filterPredicates.add( buildGlobalSearchPredicate(entityRoot, criteriaBuilder, paramValue));
                    continue;
                }
                // Validar que el campo exista en la entidad
                if (!entityHasAttribute(entityRoot, paramName)) continue;
                filterPredicates.add(buildAttributePredicate(entityRoot, criteriaBuilder, paramName, paramValue));
            }
            return criteriaBuilder.and(filterPredicates.toArray(new Predicate[0]));
        };
    }

    private boolean entityHasAttribute(Root<PlayerEntity> entityRoot, String attributeName) {
        try {
            entityRoot.get(attributeName);
            return true;
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    private Predicate buildAttributePredicate(
            Root<PlayerEntity> entityRoot,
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
            Root<PlayerEntity> entityRoot,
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
    public Optional<PlayerBO> findById(Integer playerId) {
        return jpaRepository.findById(playerId)
                .map(playerEntityMapper::toBO);
    }

    @Override
    public Optional<PlayerBO> update(Integer playerId, PlayerBO playerBO) {
        return jpaRepository.findById(playerId)
                .map(existingEntity -> {

                    existingEntity.setFirstName(playerBO.getFirstName());
                    existingEntity.setLastName(playerBO.getLastName());
                    existingEntity.setJerseyNumber(playerBO.getJerseyNumber());
                    existingEntity.setCountry(playerBO.getCountry());
                    existingEntity.setTeamId(playerBO.getTeamId());

                    PlayerEntity saved = jpaRepository.save(existingEntity);
                    return playerEntityMapper.toBO(saved);
                });
    }

    @Override
    public Optional<PlayerBO> create(PlayerBO newPlayer) {
        PlayerEntity entityToSave = playerEntityMapper.toPlayerEntity(newPlayer);
        PlayerEntity savedEntity = jpaRepository.save(entityToSave);
        return Optional.of(playerEntityMapper.toBO(savedEntity));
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
