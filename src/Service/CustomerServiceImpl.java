package Service;

import java.util.List;
import dao.CustomerDAO;
import Model.Customer;

public class CustomerServiceImpl implements ICustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();

    @Override
    public boolean addCustomer(Customer customer) {
        return customerDAO.insertCustomer(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerDAO.getCustomers();
    }

    @Override
    public boolean deleteCustomer(int customerId) {
        return customerDAO.deleteCustomer(customerId);
    }
}
