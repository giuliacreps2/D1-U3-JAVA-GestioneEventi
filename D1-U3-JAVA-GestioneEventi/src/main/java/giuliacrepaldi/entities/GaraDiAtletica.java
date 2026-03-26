package giuliacrepaldi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.UUID;

public class GaraDiAtletica extends Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gara_di_atletica_id")
    private UUID id;


    //TODO
//    @Column(name = "vincitore", nullable = false)
//    private String vincitore;

    //Costruttore
    public GaraDiAtletica(String nomeEvento, LocalDate data, ) {
        super();
    }

}
