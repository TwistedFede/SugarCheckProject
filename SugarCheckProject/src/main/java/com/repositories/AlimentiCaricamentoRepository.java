package com.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entities.Alimenti;

public interface AlimentiCaricamentoRepository extends JpaRepository<Alimenti, Integer> {
	List<Alimenti> findByNomeProdottoContaining(String nomeProdotto);
    List<Alimenti> findByNomeProdottoStartingWith(String nomeProdotto);
}
