package ra.com.model.dao;

import ra.com.model.entity.Customer;

import java.util.List;

public interface ICustomerDao {
    List<Customer> findAll();

    Customer findById(Long id);

    boolean save(Customer customer);

    boolean update(Customer customer);

    boolean delete(Customer customer);

    boolean checkEmailExist(String email);

    boolean checkUsernameExist(String username);

    boolean checkPhoneExist(String phone);
}
