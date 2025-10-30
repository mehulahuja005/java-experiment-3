package hibernatedemo;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainCRUD {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        
        Student s1 = new Student("Mehul", "Saharanpur");
        session.save(s1);

        
        Student s2 = session.get(Student.class, 1);
        if (s2 != null)
            System.out.println("Fetched: " + s2.getName() + " from " + s2.getCity());

        
        s1.setCity("Delhi");
        session.update(s1);


        tx.commit();
        session.close();
        System.out.println("CRUD operations successful!");
    }
}
