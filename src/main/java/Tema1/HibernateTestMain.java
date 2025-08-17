package Tema1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class HibernateTestMain {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        Session session = sessionFactory.openSession();
        session.beginTransaction();

        List<Excursie> excursii = session.createQuery("from Excursie", Excursie.class).list();
        for (Excursie e : excursii) {
            System.out.println(e);
        }

        session.getTransaction().commit();
        session.close();
        sessionFactory.close();
    }
}

