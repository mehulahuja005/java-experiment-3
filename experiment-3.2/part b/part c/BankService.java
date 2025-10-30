package bankdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {
    @Autowired
    private BankDAO bankDAO;

    @Transactional
    public void transferMoney(int fromId, int toId, double amount) {
        BankAccount from = bankDAO.getAccount(fromId);
        BankAccount to = bankDAO.getAccount(toId);

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        bankDAO.updateBalance(fromId, from.getBalance());
        bankDAO.updateBalance(toId, to.getBalance());

        System.out.println("₹" + amount + " transferred from " + from.getName() + " to " + to.getName());
    }
}
