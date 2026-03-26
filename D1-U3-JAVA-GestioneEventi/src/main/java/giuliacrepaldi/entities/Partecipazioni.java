package giuliacrepaldi.entities;

import giuliacrepaldi.enumeration.StatoEvento;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

import java.util.UUID;

public class Partecipazioni {
    @Id
    @Column(name = "partecipazioni_id")
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "stato_evento", nullable = false)
    private StatoEvento statoEvento;

    //Costruttore
    public Partecipazioni(UUID id, StatoEvento statoEvento) {
        this.id = id;
        this.statoEvento = statoEvento;
    }

    //Getter
    public UUID getId() {
        return id;
    }

    public StatoEvento getStatoEvento() {
        return statoEvento;
    }

    //Setter
    public void setStatoEvento(StatoEvento statoEvento) {
        this.statoEvento = statoEvento;
    }
}
