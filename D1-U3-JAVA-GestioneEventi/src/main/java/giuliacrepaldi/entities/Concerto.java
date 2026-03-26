package giuliacrepaldi.entities;

import giuliacrepaldi.enumeration.GenereConcerto;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

public class Concerto extends Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concerto_id")
    private UUID id;
    @Column(name = "titolo_concerto")
    private String titoloConcerto;

    @Enumerated(EnumType.STRING)
    @Column(name = "genere_evento")
    private GenereConcerto genereConcerto;

    @Column(name = "visibilità_concerto")
    private boolean visibilitàConcerto;

    //Costruttore
    public Concerto() {
    }

    public Concerto(String nomeEvento, LocalDate data, UUID id, String titoloConcerto, GenereConcerto genereConcerto) {
        super(nomeEvento, data);
        this.id = id;
        this.titoloConcerto = titoloConcerto;
        this.genereConcerto = genereConcerto;
    }

    //Getter & Setter
    public UUID getId() {
        return id;
    }

    public String getTituloConcerto() {
        return titoloConcerto;
    }

    public GenereConcerto getGenereConcerto() {
        return genereConcerto;
    }

    public void setGenereConcerto(GenereConcerto genereConcerto) {
        this.genereConcerto = genereConcerto;
    }

    public boolean getVisibilitàConcerto() {
        return visibilitàConcerto;
    }

    public void setVisibilitàConcerto(boolean visibilitàConcerto) {
        this.visibilitàConcerto = visibilitàConcerto;
    }

    public void setTitoloConcerto(String titoloConcerto) {
        this.titoloConcerto = titoloConcerto;
    }
}
