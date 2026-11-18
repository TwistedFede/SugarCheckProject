package com.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.entities.Utenti;
@Repository
public interface UtentiRepository extends CrudRepository<Utenti,Integer> {

  Optional <Utenti> findByEmail (String email) throws Exception;
//Utenti registrazione(String nome, String password, String email)throws Exception;
// Utenti login(String email,String password)throws Exception;
  Optional<Utenti> findByemailAndPassword(String email, String password);
  
  

}

