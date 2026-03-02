package ma.entreprise.examA;
import ma.entreprise.examA.util.HibernateUtil;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {

        HibernateUtil.getSessionFactory().openSession();
    }
}
