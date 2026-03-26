package giuliacrepaldi.entities;

import giuliacrepaldi.enumeration.EventType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "eventi")

public abstract class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "evento_id")
    private UUID id;

    @Column(name = "nome_evento", nullable = false, length = 255)
    private String nomeEvento;
    @Column(name = "data_evento", nullable = false)
    private LocalDate data;
    @Column(name = "descrizione_evento", length = 255)
    private String descrizione;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_evento", nullable = false)
    private EventType tipoEvento;
    @Column(name = "numero_max_partecipanti_evento", nullable = false)
    private int numeroMaxPartecipantiEvento;

    @OneToMany
    private List<Evento> eventi;

    //Costruttore
    public Evento() {
    }

    public Evento(String nomeEvento, LocalDate data, String descrizione, EventType tipoEvento, int numeroMaxPartecipantiEvento) {
        this.nomeEvento = nomeEvento;
        this.data = data;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numeroMaxPartecipantiEvento = numeroMaxPartecipantiEvento;
    }

    public Evento(String nomeEvento, LocalDate data) {
        this.nomeEvento = nomeEvento;
        this.data = data;
    }

    //Getter
    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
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
