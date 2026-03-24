package giuliacrepaldi.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "eventi")


public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "evento_id")
    private long id;

    @Column(name = "titolo_evento", nullable = false, length = 255)
    private String titolo;
    @Column(name = "data_evento", nullable = false)
    private LocalDate data;
    @Column(name = "descrizione_evento", length = 255)
    private String descrizione;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_evento", nullable = false)
    private EventType tipoEvento;
    @Column(name = "numero_max_partecipanti_evento", nullable = false)
    private int numeroMaxPartecipantiEvento;

    //Costruttore
    public Evento() {
    }

    public Evento(String titolo, LocalDate data, String descrizione, EventType tipoEvento, int numeroMaxPartecipantiEvento) {
        this.titolo = titolo;
        this.data = data;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numeroMaxPartecipantiEvento = numeroMaxPartecipantiEvento;
    }

    //Getter
    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescrizione() {
        return descrizione;
    }

    //Setter

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public EventType getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(EventType tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public int getNumeroMaxPartecipantiEvento() {
        return numeroMaxPartecipantiEvento;
    }

    public void setNumeroMaxPartecipantiEvento(int numeroMaxPartecipantiEvento) {
        this.numeroMaxPartecipantiEvento = numeroMaxPartecipantiEvento;
    }

}
