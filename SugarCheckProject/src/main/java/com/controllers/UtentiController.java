package com.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.UserNotFoundException;
import com.entities.Utenti;
import com.repositories.UtentiRepository;
import com.services.UtentiService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
@RestController
@RequestMapping("/api/v1")
public class UtentiController {

@Autowired
private UtentiRepository aservice;
	
@Autowired
private UtentiService service;


//API per ottenere tutti i ValoriNutrizionali

// http://localhost:8080/api/v1/end-point
// New API

/*@PostMapping("/registrazione")
public ModelAndView registrazione(@RequestParam(name = "nome") String nome,
                                  @RequestParam(name = "password") String password,
                                  @RequestParam(name = "email") String email) throws Exception {
    Utenti nuovoUtente = new Utenti(nome, email, password);
    aservice.save(nuovoUtente);
    
    String nomeTemplate = "SuccessoRegistrazione";
    ModelAndView modelAndView = new ModelAndView(nomeTemplate);
    return modelAndView;
    }*/

// Da modificare

@PostMapping("/registrazione")
public ModelAndView registrazioneCompleta(@RequestParam(name = "nome") String nome,@RequestParam(name = "cognome") String cognome,@RequestParam(name = "password") String password,
		@RequestParam(name = "email") String email, @RequestParam(name = "eta") int eta, @RequestParam(name = "genere") String genere,
		@RequestParam(name = "livelloGlicemico") double livglic,@RequestParam(name = "livelloInsulina") double LivelloIns) throws Exception {
	 // Utenti nuovoUtente = new Utenti(nome,cognome ,password, email,genere,eta,livglic,LivelloIns);
	Utenti newUser = new Utenti(nome,cognome,password,email,eta,genere,livglic,LivelloIns);
	aservice.save(newUser);
	 String nomeTemplate = "SuccessoRegistrazione";
	 ModelAndView modelAndView = new ModelAndView(nomeTemplate);
	 return modelAndView;
}



@GetMapping("/utenti/{email}")
public ResponseEntity<?>findByemail(@PathVariable String email) {
try {
return new ResponseEntity<>(service.findByEmail(email),HttpStatus.OK);
} catch(Exception e) {
return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
}
}


/*@PostMapping("/login")
public ModelAndView findByEmailAndPassword(@RequestBody Utenti utenti) {
    ModelAndView modelAndView = new ModelAndView();
    if(utenti.getEmail()==null) {
    		System.out.println("cicco gamer popo");
    		  modelAndView.setViewName("Errore");  // Nome del template senza estensione
    	        return modelAndView;	
    	}
    		try {	System.out.println("cacca popo");
        service.findByemailAndPassword(utenti.getEmail(), utenti.getPassword());
        modelAndView.setViewName("SuccessoLogin");  // Nome del template senza estensione
        return modelAndView;
        } catch (Exception e) {
        modelAndView.setViewName("Errore");  // Nome del template senza estensione
        return modelAndView;
    }
}*/

@PostMapping("/login")
public ModelAndView findByEmailAndPassword(@RequestBody Utenti utenti) {
    ModelAndView modelAndView = new ModelAndView();
    if (utenti.getEmail() == null) {
        modelAndView.setViewName("Errore");  // Nome del template senza estensione
        return modelAndView;
    }

    try {
        service.findByemailAndPassword(utenti.getEmail(), utenti.getPassword());
        modelAndView.setViewName("SugarCheckHTML");  // Nome del template senza estensione
        return modelAndView;
    } catch (UserNotFoundException e) {
        modelAndView.setViewName("Errore");  // Nome del template senza estensione
        modelAndView.addObject("message", e.getMessage()); // Passa il messaggio di errore al modello
        return modelAndView;
    } catch (Exception e) {
        modelAndView.setViewName("Errore");  // Nome del template senza estensione
        modelAndView.addObject("message", e.getMessage()); // Passa il messaggio di errore al modello
        return modelAndView;
    }
}
    


	@GetMapping("/utenti")
	public ResponseEntity<?> findAll (){
		List<Utenti> utenti = service.findAll();
		if(!utenti.isEmpty()) {
			return new ResponseEntity<>(utenti, HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
	}
	
}
	
	
	@PutMapping("/utenti/{email}")
    public ResponseEntity<?> updatePass(
            @PathVariable String email,
            @RequestParam String password,
            @RequestParam String newPassword) {
        
        try {
            Utenti updatedUtente = service.updatePass(email, password, newPassword);
            return new ResponseEntity<>(updatedUtente, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
	
	


}
	
	@PutMapping("/utente/{email}")
    public ResponseEntity<?> updateEmail(
            @PathVariable String email,
            @RequestParam String password,
            @RequestParam String newEmail) {
        
        try {
            Utenti updatedUtente = service.updatePass(email, password, newEmail);
            return new ResponseEntity<>(updatedUtente, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
	
	
	}
	
	@PutMapping("/utentee/{email}")
    public ResponseEntity<?> updateLivGlic(
            @PathVariable String email,
            @RequestParam String password,
            @RequestParam double newLivGlic) {
        
        try {
            Utenti updatedUtente = service.updateLivGlic(email, password,newLivGlic );
            return new ResponseEntity<>(updatedUtente, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
	
	
	}
	

	
	
	
	
	
	
	
	
	
        

}
    	
    	
	
	
	
	
	
	






