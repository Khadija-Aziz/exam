package ma.entreprise.examA.services;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.HibernateException;
import ma.entreprise.examA.entities.Contrat;
import ma.entreprise.examA.entities.Client;
import ma.entreprise.examA.entities.Assurance;
import ma.entreprise.examA.util.HibernateUtil;
public class ContratService extends AbstractFacade<Contrat> {

    public ContratService() {
        super(Contrat.class);
    }

    public List<Contrat> findByClient(Client client) {
        Session session = null;
        Transaction tx = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            contrats = session.getNamedQuery("findByClient")
                    .setParameter("client", client)
                    .list();

            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return contrats;
    }

    public List<Contrat> findByPrix(Date dateFin) {
        Session session = null;
        Transaction tx = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            contrats = session.getNamedQuery("findByDateFin")
                    .setParameter("dateFin", dateFin)
                    .list();

            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return contrats;
    }



    public List<Contrat> findByAssurance(Assurance assurance) {
        Session session = null;
        Transaction tx = null;
        List<Contrat> contrats = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            contrats = session.getNamedQuery("findByAssurance")
                    .setParameter("assurance", assurance)
                    .list();

            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

        return contrats;
    }
}
