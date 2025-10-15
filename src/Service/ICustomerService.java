package Service;

import java.util.List;
import Model.Customer;

public interface ICustomerService {
    boolean addCustomer(Customer customer);
    List<Customer> getAllCustomers();
    boolean deleteCustomer(int customerId);
}
