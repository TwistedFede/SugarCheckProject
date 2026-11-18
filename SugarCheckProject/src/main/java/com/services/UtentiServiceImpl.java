package com.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.UserNotFoundException;
import com.entities.Utenti;
import com.repositories.UtentiRepository;
@Service
public class UtentiServiceImpl implements UtentiService {
	
	@Autowired 
	private UtentiRepository repository;
	


	@Override
	public Utenti findByemailAndPassword(String email, String password) throws Exception {
	    Optional<Utenti> userOpt = repository.findByEmail(email);
	    
	    if (userOpt.isPresent()) {
	        Utenti user = userOpt.get();
	        if (password.equals(user.getPassword())) {
	            return user;
	        } else {
	            throw new Exception("Password non corretta");
	        }
	    } else {
	        throw new UserNotFoundException("Email non trovata nel database");
	    }
	}

	/*@Override
	public Utenti save(String nome,String cognome, String password, String email,String genere,int eta,double livglic, double LivelloIns) throws Exception {
		if(repository.findByEmail(email).isPresent()){
			throw new Exception ("L'email esiste già");
		}
		//Utenti newUser = new Utenti (nome,cognome,password,email,genere,eta,livglic,LivelloIns);
		return repository.save(newUser);
	}*/
	@Override
	public Utenti save(String nome, String cognome, String password, String email, String genere, int eta,
			double livglic, double LivelloIns) throws Exception {
		if(repository.findByEmail(email).isPresent()){
			throw new Exception ("L'email esiste già");
		}
		Utenti newUser = new Utenti(nome,cognome,password,email,eta,genere,livglic,LivelloIns);
		return repository.save(newUser);
	}
	
	@Override
	public Optional<Utenti> findByEmail(String email) throws Exception {
		return repository.findByEmail(email);
	}

	@Override
	public List<Utenti> findAll() {
		return(List <Utenti>) repository.findAll();
	}

	public Utenti updatePass(String email, String password, String newPassword) throws Exception {
	    Optional<Utenti> ut = repository.findByemailAndPassword(email, password);

	    if (ut.isPresent()) {
	        Utenti utente = ut.get();
	        
	        utente.setPassword(newPassword);
	        repository.save(utente);
	        
	        return utente;
	    } else {
	        throw new Exception("Credenziali non valide."); 
  }	
}

	@Override
	public Utenti updateEmail(String email, String password, String newEmail) throws Exception {
	    Optional<Utenti> ut2 = repository.findByemailAndPassword(email, password);
	    
	    if (ut2.isPresent()) {
	        Utenti utente = ut2.get();
	        
	        utente.setEmail(newEmail);
	        repository.save(utente);
	        
	        return utente;
	    } else {
	        throw new Exception("Credenziali non valide."); 
	    }

	}

	@Override
	public Utenti updateLivGlic(String email, String password, double newLivGlic) throws Exception {
		Optional <Utenti> utent = repository.findByemailAndPassword(email, password);
		
		if(utent.isPresent()) {
			Utenti utente = utent.get();
			utente.setLivglic(newLivGlic);
			repository.save(utente);
			return utente;
			
			
		} else {
			throw new Exception("Credenziali non trovate");
		}
	}

	
	}



	

	
