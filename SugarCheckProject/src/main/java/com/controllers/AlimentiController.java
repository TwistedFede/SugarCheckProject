package com.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entities.Alimenti;
import com.services.AlimentiService;
@RestController
@RequestMapping("api/v1")
public class AlimentiController {

	@Autowired
	private AlimentiService service;	
	
	// API per ottenere tutti i ValoriNutrizionali
	
	// http://localhost:8080/api/v1/end-point
	// New API
	@GetMapping("/Alimenti")
	public ResponseEntity<?> findAll() {
		List<Alimenti> alimenti = service.findAll();
		if(!alimenti.isEmpty()) {
			return new ResponseEntity<>(alimenti, HttpStatus.OK);
		}else {
			return new ResponseEntity<>(" Not found ", HttpStatus.OK);
		}
	}
	
	// API per ottenere un Alimenti per id
	// http://localhost:8080/api/v1/Alimenti/
	@GetMapping("/Alimenti/{id}")
	public ResponseEntity<?> findById(@PathVariable Integer id){
		try {
			return new ResponseEntity<>(service.findById(id), HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
	}
	// API per salvare gli Alimenti
	// http://localhost:8080/api/v1/Alimenti
	@PostMapping("/Alimenti")
	public ResponseEntity<Alimenti> save(@RequestBody Alimenti alimenti){
		return new ResponseEntity<>(service.save(alimenti), HttpStatus.OK);
		
	}
		// API per cancellare un ValoriNutrizionale
		// http://localhost:8080/api/v1/ValoriNutrizionali
		@DeleteMapping("/Alimenti/{id}")
		public ResponseEntity<String> deleteById(@PathVariable Integer id){
			try {
				service.deleteById(id);
				return new ResponseEntity<>("valori nutrizionali with id "+id+" deleted", HttpStatus.OK);
			}catch(Exception e){
				return new ResponseEntity<>("valori nutrizionali with id "+id+" Not Found", HttpStatus.NOT_FOUND);
			}
		}
		// API per aggiornare un ValoriNutrizionali
		// http://localhost:8080/api/v1/ValoriNutrizionali/2
		@PutMapping("/Alimenti/{id}")
		public ResponseEntity<?> updateById(@PathVariable Integer id,@RequestBody Alimenti alimenti){
			try {
				return new ResponseEntity<>(service.updateById(id,alimenti), HttpStatus.OK);
			}catch(Exception e){
				return new ResponseEntity<>("valori nutrizionali with id "+id+" Not Found", HttpStatus.NOT_FOUND);
			}
		}
		/*@GetMapping("/by-nomeProdotto/{nomeProdotto}")
		public ResponseEntity<?> findBynomeProdotto(@PathVariable String nomeProdotto) {
			try{
				List<Alimenti> alimenti = service.findBynomeProdotto(nomeProdotto);
				return new  ResponseEntity<> (alimenti, HttpStatus.OK);
			}catch(Exception e) {
				return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
			}

		}*/
		
		@GetMapping("/by-nomeProdotto2/{nomeProdotto2}")
	    public List<Alimenti> getAlimentiByNomeProdotto2(@PathVariable String nomeProdotto) {
	        return service.findByNomeProdottoContaining(nomeProdotto);
	    }
	
		@GetMapping("/by-marca/{marca}")
		public ResponseEntity<?> findBymarca(@PathVariable String marca) {
			try{
				List<Alimenti> alimenti = service.findBymarca(marca);
				return new  ResponseEntity<> (alimenti, HttpStatus.OK);
			}catch(Exception e) {
				return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
			}

		}
		 @GetMapping("/by-nomeProdotto/{nomeProdotto}")
		    public List<Alimenti> getAlimentiByNomeProdotto(@PathVariable String nomeProdotto) {
		        return service.findByNomeProdottoStartingWith(nomeProdotto);
		    }
		
		
	
}
