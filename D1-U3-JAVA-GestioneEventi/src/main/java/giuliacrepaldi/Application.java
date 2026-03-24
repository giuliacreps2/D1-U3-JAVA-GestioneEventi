package giuliacrepaldi;

import giuliacrepaldi.dao.EventsDAO;
import giuliacrepaldi.entities.EventType;
import giuliacrepaldi.entities.Evento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("D1-U3-gestione_eventi");


    public static void main(String[] args) {
        EntityManager em = emf.createEntityManager();
        EventsDAO eventsDAO = new EventsDAO(em);

        Evento e1 = new Evento("La notte Rosa", LocalDate.of(2026, 7, 7), "La notte Riminese", EventType.PUBBLICO, 500);
        //Evento e2 = new Evento();
        // Evento e3 = new Evento();

        eventsDAO.save(e1);
        // System.out.println("Hello World!");
    }
}
