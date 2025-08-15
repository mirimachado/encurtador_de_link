package com.example.encurtador_de_link.repository;

import com.example.encurtador_de_link.model.URLShortnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface URLShortnerRepository extends JpaRepository<URLShortnerEntity, Long> {
    Optional<URLShortnerEntity> findById(Long id);
}
