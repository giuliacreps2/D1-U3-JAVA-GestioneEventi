package giuliacrepaldi.entities;

import giuliacrepaldi.enumeration.Sesso;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.UUID;

public class Persona {
    @Id
    @Column(name = "persona_id")
    private UUID id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;
    @Column(name = "cognome", nullable = false, length = 255)
    private String cognome;
    @Column(name = "email", nullable = false, length = 255)
    private String email;
    @Column(name = "data_di_nascita", nullable = false)
    private LocalDate dataNascita;
    @Enumerated(EnumType.STRING)
    @Column(name = "sesso")
    private Sesso sesso;

//TODO
//    @Column(name = "lista_partecipazioni")
//    private

    //Costruttore
    public Persona() {

    }

    public Persona(UUID id, String nome, String cognome, String email) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
    }

    public Persona(UUID id, String nome, String cognome, String email, LocalDate dataNascita, Sesso sesso) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataNascita = dataNascita;
        this.sesso = sesso;
    }

    //Getter
    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    //Setter
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    public Sesso getSesso() {
        return sesso;
    }

    public void setSesso(Sesso sesso) {
        this.sesso = sesso;
    }
}
