package Tema1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class RezervareHibernateRepository implements IRezervareRepository {

    private final SessionFactory sessionFactory;

    public RezervareHibernateRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Optional<Rezervare> findOne(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            Rezervare rezervare = session.get(Rezervare.class, id);
            return Optional.ofNullable(rezervare);
        }
    }

    @Override
    public Iterable<Rezervare> findAll() {
        try (Session session = sessionFactory.openSession()) {
            List<Rezervare> rezervari = session.createQuery("from Rezervare", Rezervare.class).list();
            return rezervari;
        }
    }

    @Override
    public Optional<Rezervare> save(Rezervare entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.save(entity);
            tx.commit();
            return Optional.of(entity);
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<Rezervare> update(Rezervare entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.update(entity);
            tx.commit();
            return Optional.of(entity);
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<Rezervare> delete(Integer id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Rezervare rezervare = session.get(Rezervare.class, id);
            if (rezervare != null) {
                session.delete(rezervare);
                tx.commit();
                return Optional.of(rezervare);
            } else {
                tx.rollback();
                return Optional.empty();
            }
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
            return Optional.empty();
        }
    }
}
