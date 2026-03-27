package com.prova.cartellaesattoriale.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "contribuente")
public class Contribuente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "cognome")
    private String cognome;

    @Column(name = "datadinascita")
    private LocalDate dataDiNascita;

    @Column(name = "codicefiscale")
    private String codiceFiscale;

    @Column(name = "indirizzo")
    private String indirizzo;

    private List<CartellaEsattoriale> cartelleEsattoriali;

    public Contribuente(){}

    public Contribuente(String nome, String cognome, LocalDate dataDiNascita, String codiceFiscale, String indirizzo) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.codiceFiscale = codiceFiscale;
        this.indirizzo = indirizzo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public List<CartellaEsattoriale> getCartelleEsattoriali() {
        return cartelleEsattoriali;
    }

    public void setCartelleEsattoriali(List<CartellaEsattoriale> cartelleEsattoriali) {
        this.cartelleEsattoriali = cartelleEsattoriali;
    }
}
