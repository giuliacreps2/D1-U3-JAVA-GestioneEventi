package giuliacrepaldi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.UUID;

public class Location {
    @Id
    @Column(name = "location_id")
    private UUID id;

    @Column(name = "nome_location", nullable = false, length = 255)
    private String nomeLocation;
    @Column(name = "città_location", nullable = false, length = 255)
    private String cittàLocation;

    //Costruttore
    public Location() {
    }

    public Location(UUID id, String nomeLocation, String cittàLocation) {
        this.id = id;
        this.nomeLocation = nomeLocation;
        this.cittàLocation = cittàLocation;
    }

    //Getter
    public UUID getId() {
        return id;
    }

    public String getNomeLocation() {
        return nomeLocation;
    }

    public void setNomeLocation(String nomeLocation) {
        this.nomeLocation = nomeLocation;
    }


    //Setter

    public String getCittàLocation() {
        return cittàLocation;
    }

    public void setCittàLocation(String cittàLocation) {
        this.cittàLocation = cittàLocation;
    }
}
