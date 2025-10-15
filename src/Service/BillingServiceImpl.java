package Service;

import java.util.List;
import dao.BillingDAO;
import Model.Billing;

public class BillingServiceImpl implements IBillingService {

    private BillingDAO billDAO = new BillingDAO();

    @Override
    public boolean addBill(Billing bill) {
        return billDAO.addBill(bill);
    }

    @Override
    public List<Billing> getAllBills() {
        return billDAO.getBills();
    }

    @Override
    public boolean deleteBill(int billId) {
        return billDAO.deleteBill(billId);
    }
}
