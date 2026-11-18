package com.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.entities.Alimenti;

@Repository
public interface AlimentiRepository extends CrudRepository<Alimenti, Integer>{
	List<Alimenti> findBynomeProdotto(String nomeProdotto);
	List<Alimenti> findBymarca(String Marca);
}
