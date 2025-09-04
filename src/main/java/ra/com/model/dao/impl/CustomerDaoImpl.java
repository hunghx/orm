package ra.com.model.dao.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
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
        Session session = sessionFactory.openSession();
        List<Customer> list = session.createQuery("FROM Customer ", Customer.class).getResultList();
        session.close();
        return list;
    }

    @Override
    public Customer findById(Long id) {
        Session session = sessionFactory.openSession();
        Customer customer = session.get(Customer.class, id);
        session.close();
        return customer;
    }

    @Override
    public boolean save(Customer customer) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.save(customer);
            transaction.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Customer customer) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.update(customer);
            transaction.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Customer customer) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.delete(customer);
            transaction.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    private boolean checkExist(String field, String value) {
        Session session = sessionFactory.openSession();
        String hql = "SELECT COUNT(c.id) FROM Customer c WHERE c." + field + " = :value";
        TypedQuery<Long> query = session.createQuery(hql, Long.class);
        query.setParameter("value", value);
        Long count = query.getSingleResult();
        session.close();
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