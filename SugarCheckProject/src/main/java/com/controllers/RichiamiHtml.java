package com.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/api/v1")
public class RichiamiHtml {
	
	@GetMapping("/registrazione")
	public String VederePaginahtlm() {
	    return "Registrazione";
	}
	
	@GetMapping("/registrazione2")
	public String VederePaginahtlm2() {
	    return "Registrazione2";
	}
	@GetMapping("/registrazione3")
	public String VederePaginahtlm3() {
	    return "RegistrazioneFede";
	}
	
	@GetMapping("/Ricercacibi")
	public String Paginacibo() {
	    return "Html completo con la possibilità di calcolare la glicemia";
	}
	
	@GetMapping("/login")
	public String loginPagina() {
		return "Login";
	}
	
	@GetMapping("/errore404")
	public String erroreLogin() {
		return "Errore";
	}
	
	@GetMapping("/SugarCheckHTML")
	public String home() {
		return "SugarCheckHTML";
	}
	@GetMapping("/PAGINA2")
	public String pagina2() {
		return "PAGINA2";
	}
	@GetMapping("/login2")
	public String loginPagina2() {
		return "loginHTML";
	}
	@GetMapping("/PAGINA3")
	public String pagina3() {
		return "PAGINA3";
	}
	@GetMapping("/DAJE")
	public String daje() {
		return "DAJE";
	}
	//
	//hTML
}