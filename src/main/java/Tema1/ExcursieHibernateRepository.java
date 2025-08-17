package Tema1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class ExcursieHibernateRepository implements IExcursieRepository {

    private final SessionFactory sessionFactory;

    public ExcursieHibernateRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Optional<Excursie> findOne(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            Excursie excursie = session.get(Excursie.class, id);
            return Optional.ofNullable(excursie);
        }
    }

    @Override
    public Iterable<Excursie> findAll() {
        try (Session session = sessionFactory.openSession()) {
            List<Excursie> excursii = session.createQuery("from Excursie", Excursie.class).list();
            return excursii;
        }
    }

    @Override
    public Optional<Excursie> save(Excursie entity) {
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
    public Optional<Excursie> update(Excursie entity) {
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
    public Optional<Excursie> delete(Integer id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Excursie excursie = session.get(Excursie.class, id);
            if (excursie != null) {
                session.delete(excursie);
                tx.commit();
                return Optional.of(excursie);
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

    @Override
    public void updateLocuriDisponibile(Excursie excursie) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.update(excursie);
            tx.commit();
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        }
    }


    @Override
    public void adaugaRezervare(Integer excursieId, String numeClient, String telefon, int nrBilete) {

    }

    @Override
    public Excursie findById(int excursieId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Excursie.class, excursieId);
        }
    }

}
