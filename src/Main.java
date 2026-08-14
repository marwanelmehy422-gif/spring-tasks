
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure("hibernate-config.xml")
                .addAnnotatedClass(Users.class)
                .buildSessionFactory();

        Session session = sessionFactory.getCurrentSession();

        Users user = new Users("madKing", "123", "sss@gmail.com");

        session.beginTransaction();
        session.save(user);
        session.getTransaction().commit();


    }
}