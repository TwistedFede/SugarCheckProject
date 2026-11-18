package com.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entities.Utenti;

public interface UtentiRep extends JpaRepository<Utenti,Integer> {
	Utenti findByemailAndPassword(String email, String password) throws Exception;
	


}
