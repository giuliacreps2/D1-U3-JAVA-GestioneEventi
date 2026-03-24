package giuliacrepaldi.dao;

import giuliacrepaldi.entities.Evento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventsDAO {
    private final EntityManager em;

    public EventsDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Evento nuovoEvento) {
        EntityTransaction transaction = em.getTransaction();
        em.getTransaction().begin();
        em.persist(nuovoEvento);
        transaction.commit();
        System.out.println("Evento" + nuovoEvento.getTitolo() + " salvato con successo!");
    }

    public Evento findById(int id) {
        Evento found = em.find(Evento.class, id);
        if (found == null) throw new RuntimeException("Evento non trovato");
        {
            return found;
        }
    }

    public void findByIdAndDelete(long id) {
        Evento found = em.find(Evento.class, id);
        EntityTransaction transaction = this.em.getTransaction();
        transaction.begin();
        em.remove(found);
        transaction.commit();
        System.out.println("Evento: " + found.getTitolo() + " è stato eliminato con successo con successo!");
    }


}
