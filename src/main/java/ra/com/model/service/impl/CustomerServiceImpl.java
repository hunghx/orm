package ra.com.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.com.model.dao.ICustomerDao;
import ra.com.model.entity.Customer;
import ra.com.model.service.ICustomerService;

import java.util.List;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private ICustomerDao customerDao;

    @Override
    @Transactional(readOnly = true)
    public List<Customer> findAll() {
        return customerDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return customerDao.findById(id);
    }

    @Override
    @Transactional
    public boolean save(Customer customer) {
        return customerDao.save(customer);
    }

    @Override
    @Transactional
    public boolean update(Customer customer) {
        return customerDao.update(customer);
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        Customer customer = customerDao.findById(id);
        if (customer != null) {
            customerDao.delete(customer);
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean checkEmailExist(String email) {
        return customerDao.checkEmailExist(email);
    }

    @Override
    @Transactional
    public boolean checkUsernameExist(String username) {
        return customerDao.checkUsernameExist(username);
    }

    @Override
    @Transactional
    public boolean checkPhoneExist(String phone) {
        return customerDao.checkPhoneExist(phone);
    }
}
