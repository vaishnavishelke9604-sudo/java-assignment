
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;

public class Task1Test {

    @Test
    public void testGetOverdueLoans() {

        Task1 service = new Task1();

        List<LoanAccount> accounts = new ArrayList<>();

        LoanAccount overdueLoan = new LoanAccount();
        overdueLoan.setAccountId("ACC001");
        overdueLoan.setDueDate(new Date(System.currentTimeMillis() - 86400000));
        overdueLoan.setOutstandingBalance(5000);

        LoanAccount zeroBalanceLoan = new LoanAccount();
        zeroBalanceLoan.setAccountId("ACC002");
        zeroBalanceLoan.setDueDate(new Date(System.currentTimeMillis() - 86400000));
        zeroBalanceLoan.setOutstandingBalance(0);

        LoanAccount nullDueDateLoan = new LoanAccount();
        nullDueDateLoan.setAccountId("ACC003");
        nullDueDateLoan.setDueDate(null);
        nullDueDateLoan.setOutstandingBalance(2000);

        accounts.add(overdueLoan);
        accounts.add(zeroBalanceLoan);
        accounts.add(nullDueDateLoan);

        List<LoanAccount> result =
                service.getOverdueLoans(accounts);

    
        assertEquals(1, result.size());


        assertEquals("ACC001", result.get(0).getAccountId());
    }
}
