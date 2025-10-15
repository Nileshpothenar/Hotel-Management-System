package Service;

import java.util.List;
import Model.Billing;

public interface IBillingService {
    boolean addBill(Billing bill);
    List<Billing> getAllBills();
    boolean deleteBill(int billId);
}
