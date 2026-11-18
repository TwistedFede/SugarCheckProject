package com.services;

import java.util.List;
import java.util.Optional;

import com.entities.Alimenti;


public interface AlimentiService {
	
	
	// Resistituisce tutti gli alimenti
	List<Alimenti> findAll();
	
	
	// Restituisce un alimento di cui si conosce l'id
	Alimenti findById(Integer codiceAlimenti) throws Exception;
	
	
	// Salva un nuovo Alimento
	Alimenti save(Alimenti alimenti);
	
	
	// Cancella un alimento di id specificato 
	void deleteById(Integer codiceAlimenti) throws Exception;
	
	
	// Aggiorna un alimento dall'id
	Alimenti updateById(Integer codiceAlimenti, Alimenti alimenti) throws Exception;
	
	void loadDataFromCsv(String filePath)throws Exception;
	
	List<Alimenti> findBynomeProdotto(String nomeProdotto) throws Exception;
	
	List<Alimenti> findBymarca(String marca) throws Exception;
	
	List<Alimenti> findByNomeProdottoContaining(String nomeProdotto);


	List<Alimenti> findByNomeProdottoStartingWith(String nomeProdotto);



	
	

}
