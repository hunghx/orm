package ra.com.model.service;

import ra.com.model.entity.Customer;

import java.util.List;

public interface ICustomerService {
    List<Customer> findAll();

    Customer findById(Long id);

    boolean save(Customer customer);

    boolean update(Customer customer);

    boolean delete(Long id);

    boolean checkEmailExist(String email);

    boolean checkUsernameExist(String username);

    boolean checkPhoneExist(String phone);
}
