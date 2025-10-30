package bankdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BankDAO {
    @Autowired
    private SessionFactory sessionFactory;

    public void updateBalance(int id, double newBalance) {
        Session session = sessionFactory.getCurrentSession();
        BankAccount acc = session.get(BankAccount.class, id);
        acc.setBalance(newBalance);
        session.update(acc);
    }

    public BankAccount getAccount(int id) {
        return sessionFactory.getCurrentSession().get(BankAccount.class, id);
    }
}
