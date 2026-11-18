package com.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "alimenti")
public class Alimenti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codiceAlimenti;

    @Column(nullable = false, unique = false, length = 500)
    private String nomeProdotto;

    @Column(nullable = false, unique = false, length = 500)
    private String marca;
    
    @Column(nullable = false, unique = false)
    private Double calorie;

    @Column(nullable = false, unique = false)
    private Double grassi;

    @Column(nullable = false, unique = false)
    private Double carboidrati;

    @Column(nullable = false, unique = false)
    private Double zucchero;

    @Column(nullable = false, unique = false)
    private Double fibre;

    @Column(nullable = false, unique = false)
    private Double proteine;

    @Column(nullable = false, unique = false)
    private Double sale;
  
    public Double getCalorie() {
		return calorie;
	}
	public void setCalorie(Double calorie) {
		this.calorie = calorie;
	}
	public Double getGrassi() {
		return grassi;
	}
	public void setGrassi(Double grassi) {
		this.grassi = grassi;
	}
	public Double getCarboidrati() {
		return carboidrati;
	}
	public void setCarboidrati(Double carboidrati) {
		this.carboidrati = carboidrati;
	}
	public Double getZucchero() {
		return zucchero;
	}
	public void setZucchero(Double zucchero) {
		this.zucchero = zucchero;
	}
	public Double getFibre() {
		return fibre;
	}
	public void setFibre(Double fibre) {
		this.fibre = fibre;
	}
	public Double getProteine() {
		return proteine;
	}
	public void setProteine(Double proteine) {
		this.proteine = proteine;
	}
	public Double getSale() {
		return sale;
	}
	public void setSale(Double sale) {
		this.sale = sale;
	}
    public Integer getCodiceAlimenti() {
        return codiceAlimenti;
    }
    public void setCodiceAlimenti(Integer codiceAlimenti) {
        this.codiceAlimenti = codiceAlimenti;
    }
    public String getNomeProdotto() {
        return nomeProdotto;
    }
    public void setNomeProdotto(String nomeProdotto) {
        this.nomeProdotto = nomeProdotto;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
	@Override
	public String toString() {
		return "Alimenti [getCalorie()=" + getCalorie() + ", getGrassi()=" + getGrassi() + ", getCarboidrati()="
				+ getCarboidrati() + ", getZucchero()=" + getZucchero() + ", getFibre()=" + getFibre()
				+ ", getProteine()=" + getProteine() + ", getSale()=" + getSale() + ", getCodiceAlimenti()="
				+ getCodiceAlimenti() + ", getNomeProdotto()=" + getNomeProdotto() + ", getMarca()=" + getMarca() + "]";
	}
}
