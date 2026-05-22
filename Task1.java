import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Prevent NullPointerException when accounts list is null
        if (accounts == null) {
            return new ArrayList<>();
        }

        // FIX: Initialize result list before adding elements
        List<LoanAccount> result = new ArrayList<>();

        Date currentDate = new Date();

        for (LoanAccount account : accounts) {

            // FIX: Prevent NullPointerException if list contains null account
            if (account == null) {
                continue;
            }

            Date dueDate = account.getDueDate();

            // FIX: dueDate may be null for restructured accounts
            if (dueDate != null
                    && dueDate.before(currentDate)
                    && account.getOutstandingBalance() > 0) {

                // FIX: Only accounts with positive outstanding balance
                // should be treated as overdue
                result.add(account);
            }
        }

        return result;
    }
}
