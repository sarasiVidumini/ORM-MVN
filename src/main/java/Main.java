import config.FactoryConfiguration;
import entity.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {
//      saveCustomer();
//        getCustomer();
//        mergeCustomer();
     deleteCustomer(7);
    }



    private static void getCustomer(){
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer=session.get(Customer.class, 1);
        System.out.println(customer.toString());
    }

    private static void saveCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();

        Customer customer = new Customer();
        customer.setName("Kamal");

        Transaction transaction =session.beginTransaction();

//        session.save(customer);

        session.persist(customer);
        transaction.commit();
    }

    public static void mergeCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, 7);
        System.out.println(customer.toString());
        customer.setName("Namal");

        Transaction transaction =session.beginTransaction();
        session.merge(customer);
        transaction.commit();

    }

    public static void deleteCustomer(int id) {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, id);
        session.delete(customer);

        Transaction transaction =session.beginTransaction();
        session.delete(customer);
        transaction.commit();
    }
}
