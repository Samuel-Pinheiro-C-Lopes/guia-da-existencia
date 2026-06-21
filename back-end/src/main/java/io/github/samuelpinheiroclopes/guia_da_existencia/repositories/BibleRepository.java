package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;

@Repository
public interface BibleRepository extends JpaRepository<BibleEntity, String> { }
