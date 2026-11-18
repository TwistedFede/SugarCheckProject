package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "utenti")
public class Utenti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
	
	@Column (nullable = false)
	private String nome;
	
	@Column (nullable = true)
	private String cognome;
	
	@Column (nullable = true)
	private String genere;
	
	@Column (nullable = true)
	private Integer eta;
	
	@Column (nullable = false)
	private String email;
	
	@Column (nullable = true)
	private double livglic;
	
	@Column (nullable = false)
	private String password;
	
	@Column (nullable = true)
	private double LivelloIns;
	
	public Utenti() {
	}
	public Utenti(String nome, String password, String email) {
		this.nome = nome;
		this.password = password;
		this.email = email;
	}

	public Utenti(String nome, String cognome,String password, String genere, Integer eta, String email, double livglic,double livelloIns) {
		this.nome = nome;
		this.cognome = cognome;
			this.password = password;
		this.genere = genere;
		this.eta = eta;
		this.email = email;
		this.livglic = livglic;
		this.LivelloIns = livelloIns;
	}
	
	public double getLivelloIns() {
		return LivelloIns;
	}
	public void setLivelloIns(double livelloIns) {
		LivelloIns = livelloIns;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

    // Getter e setter
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public Integer getEta() {
        return eta;
    }

    public void setEta(Integer eta) {
        this.eta = eta;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getLivglic() {
        return livglic;
    }

    public void setLivglic(double livglic) {
        this.livglic = livglic;
    }
}

