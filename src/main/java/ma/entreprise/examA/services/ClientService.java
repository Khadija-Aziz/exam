package ma.entreprise.examA.services;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.HibernateException;
import ma.entreprise.examA.entities.Client;
import ma.entreprise.examA.entities.Contrat;
import ma.entreprise.examA.util.HibernateUtil;
public class ClientService extends AbstractFacade<Client> {

    public ClientService() {
        super(Client.class);
    }

    public List<Client> findByCin(String cin) {
        Session session = null;
        Transaction tx = null;
        List<Client> clients = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            clients = session.getNamedQuery("findByCin")
                    .setParameter("cin", cin)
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

        return clients;
    }
}
