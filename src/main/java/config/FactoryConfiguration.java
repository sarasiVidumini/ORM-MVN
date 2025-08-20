package config;

import entity.manytoMany.Course;
import entity.manytoMany.Student;
import entity.oneToMany.Order;
import entity.oneToMany.User;
import entity.oneToOne.Client;
import entity.oneToOne.Passport;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FactoryConfiguration {

    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory  sessionFactory;

    private FactoryConfiguration() {
        Configuration configuration = new Configuration().configure();

//        must be using that
//        configuration.addAnnotatedClass(Customer.class);
//       configuration.addAnnotatedClass(Client.class);
//       configuration.addAnnotatedClass(Passport.class);
        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(Order.class);
//        configuration.addAnnotatedClass(Student.class);
//        configuration.addAnnotatedClass(Course.class);


        sessionFactory = configuration.buildSessionFactory();
    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ? new FactoryConfiguration() : factoryConfiguration;
    }

    public Session getSession() {
        return sessionFactory.openSession();
    }
}
