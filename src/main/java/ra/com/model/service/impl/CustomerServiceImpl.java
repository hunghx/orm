package ra.com.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.com.model.dao.ICustomerDao;
import ra.com.model.dto.CustomerAdd;
import ra.com.model.entity.Customer;
import ra.com.model.service.ICustomerService;

import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private ICustomerDao customerDao;

    @Override
    public List<Customer> findAll() {
        return customerDao.findAll();
    }

    @Override
    public Customer findById(Long id) {
        return customerDao.findById(id);
    }

    @Override
    public boolean save(CustomerAdd customer) {
        Customer en = new Customer();
        en.setEmail(customer.getEmail());
        en.setUsername(customer.getUsername());
        en.setPhone(customer.getPhone());
        en.setPassword(customer.getPassword());
        en.setRole(customer.getRole());
        return customerDao.save(en);
    }

    @Override
    public boolean update(Customer customer) {
        return customerDao.update(customer);
    }

    @Override
    public boolean delete(Long id) {
        Customer customer = customerDao.findById(id);
        if (customer != null) {
            customerDao.delete(customer);
            return true;
        }
        return false;
    }

    @Override
    public boolean checkEmailExist(String email) {
        return customerDao.checkEmailExist(email);
    }

    @Override
    public boolean checkUsernameExist(String username) {
        return customerDao.checkUsernameExist(username);
    }

    @Override
    public boolean checkPhoneExist(String phone) {
        return customerDao.checkPhoneExist(phone);
    }
}
