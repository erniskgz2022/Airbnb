package java19.dao.Impl;

import java19.Entity.Customer;
import java19.dao.GenericDao;
import java19.util.Util;
import org.hibernate.Session;

import java.util.List;

public class CustomerDaoImpl implements GenericDao<Customer> {
    @Override
    public void create(Customer customer) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            session.persist(customer);
            session.getTransaction().commit();
        }
    }

    @Override
    public List<Customer> getAll() {
        try(Session session = Util.getSession().openSession()) {
            return session.createQuery("from Customer", Customer.class).list();
        }

    }

    @Override
    public Customer findById(Long id) {
        try(Session session = Util.getSession().openSession()) {
            Customer customer = session.find(Customer.class, id);
            if (customer != null) {
                System.out.println("Customer not found");
            }else {
                System.out.println("Customer found");
            }
            return customer;
        }
    }

    @Override
    public void update(Long id, Customer customer) {
        try(Session session = Util.getSession().openSession()) {
            Customer customer1 = session.find(Customer.class, id);
            if (customer1 != null) {
                customer1.setFirstName(customer.getFirstName());
                customer1.setLastName(customer.getLastName());
                customer1.setEmail(customer.getEmail());
                customer1.setDateOfBirth(customer.getDateOfBirth());
                customer1.setGender(customer.getGender());
                customer1.setNationality(customer.getNationality());
                customer1.setFamilyStatus(customer.getFamilyStatus());
                session.merge(customer1);
                System.out.println("Customer updated");
            }
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        try(Session session = Util.getSession().openSession()) {
            Customer customer = session.find(Customer.class, id);
            if (customer != null) {
                session.remove(customer);
                System.out.println("Customer deleted");
            }else  {
                System.out.println("Customer not found");
            }
            session.getTransaction().commit();
        }catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
