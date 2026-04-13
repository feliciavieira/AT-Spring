package com.guilda.registro_aventureiros.repository.jpa;

import com.guilda.registro_aventureiros.model.Aventureiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long> {
}