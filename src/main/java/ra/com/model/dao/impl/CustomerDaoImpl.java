package ra.com.model.dao.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.com.model.dao.ICustomerDao;
import ra.com.model.entity.Customer;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CustomerDaoImpl implements ICustomerDao {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Customer> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("FROM Customer ", Customer.class).getResultList();
    }

    @Override
    public Customer findById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Customer.class, id);
    }

    @Override
    public boolean save(Customer customer) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.save(customer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Customer customer) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(customer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Customer customer) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.delete(customer);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean checkExist(String field, String value) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "SELECT COUNT(c.id) FROM Customer c WHERE c." + field + " = :value";
        TypedQuery<Long> query = session.createQuery(hql, Long.class);
        query.setParameter("value", value);
        Long count = query.getSingleResult();
        return count > 0;
    }


    @Override
    public boolean checkEmailExist(String email) {
        return checkExist("email", email);
    }

    @Override
    public boolean checkUsernameExist(String username) {
        return checkExist("username", username);
    }

    @Override
    public boolean checkPhoneExist(String phone) {
        return checkExist("phone", phone);
    }
}