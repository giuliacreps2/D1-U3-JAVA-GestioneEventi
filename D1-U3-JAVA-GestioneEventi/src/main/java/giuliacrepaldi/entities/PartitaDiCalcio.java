package giuliacrepaldi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.UUID;

public class PartitaDiCalcio extends Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "partita_id")
    private UUID id;

    @Column(name = "squadra_di_calcio", nullable = false, length = 255)
    private String squadra;
    @Column(name = "squadra_ospite", nullable = false, length = 255)
    private String squadraOspite;
    @Column(name = "squadra_vincente", nullable = false, length = 255)
    private String squadraVincente;
    @Column(name = "numero_gol_squadra_di_casa", nullable = false)
    private int numeroGolSquadraDiCasa;
    @Column(name = "numero_gol_squadra_ospite", nullable = false)
    private int numeroGolSquadraOspite;

    //Costruttore
    public PartitaDiCalcio() {
    }

    public PartitaDiCalcio(String nomeEvento, LocalDate data, UUID id, String squadra, String squadraOspite, String squadraVincente, int numeroGolSquadraDiCasa, int numeroGolSquadraOspite) {
        super(nomeEvento, data);
        this.squadra = squadra;
        this.squadraOspite = squadraOspite;
        this.squadraVincente = squadraVincente;
        this.numeroGolSquadraDiCasa = numeroGolSquadraDiCasa;
        this.numeroGolSquadraOspite = numeroGolSquadraOspite;
    }

    public PartitaDiCalcio(UUID id, String squadra, String squadraOspite, String squadraVincente, int numeroGolSquadraDiCasa, int numeroGolSquadraOspite) {
        this.id = id;
        this.squadra = squadra;
        this.squadraOspite = squadraOspite;
        this.squadraVincente = squadraVincente;
        this.numeroGolSquadraDiCasa = numeroGolSquadraDiCasa;
        this.numeroGolSquadraOspite = numeroGolSquadraOspite;
    }

    
    //Getter
    public UUID getId() {
        return id;
    }

    public String getSquadra() {
        return squadra;
    }

    //Setter
    public void setSquadra(String squadra) {
        this.squadra = squadra;
    }

    public String getSquadraOspite() {
        return squadraOspite;
    }

    public void setSquadraOspite(String squadraOspite) {
        this.squadraOspite = squadraOspite;
    }

    public String getSquadraVincente() {
        return squadraVincente;
    }

    public void setSquadraVincente(String squadraVincente) {
        this.squadraVincente = squadraVincente;
    }

    public int getNumeroGolSquadraDiCasa() {
        return numeroGolSquadraDiCasa;
    }

    public void setNumeroGolSquadraDiCasa(int numeroGolSquadraDiCasa) {
        this.numeroGolSquadraDiCasa = numeroGolSquadraDiCasa;
    }

    public int getNumeroGolSquadraOspite() {
        return numeroGolSquadraOspite;
    }

    public void setNumeroGolSquadraOspite(int numeroGolSquadraOspite) {
        this.numeroGolSquadraOspite = numeroGolSquadraOspite;
    }
}
