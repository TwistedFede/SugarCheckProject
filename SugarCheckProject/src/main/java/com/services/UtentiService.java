package com.services;

import java.util.List;
import java.util.Optional;

import com.entities.Utenti;

public interface UtentiService {
Optional<Utenti> findByEmail (String email) throws Exception;
List <Utenti> findAll();
Utenti findByemailAndPassword(String email, String password) throws Exception;
Utenti save(String nome,String cognome, String password, String email,String genere,int eta,double livglic,double LivelloIns) throws Exception;
Utenti updatePass(String email, String password, String newPassword) throws Exception;
Utenti updateEmail(String email,String password, String newEmail) throws Exception;
Utenti updateLivGlic(String email, String password, double newLivGlic) throws Exception;
}
