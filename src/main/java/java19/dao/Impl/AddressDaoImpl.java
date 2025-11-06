package java19.dao.Impl;

import java19.Entity.Address;
import java19.dao.AddressDao;
import java19.util.Util;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import java.util.List;

public class AddressDaoImpl implements AddressDao {

    @Override
    public List<Address> getAll() {
        try (Session session = Util.getSession().openSession()) {
            return session.createQuery("from Address", Address.class).list();
        }
    }

    @Override
    public Address getById(Long id) {
        try (Session session = Util.getSession().openSession()) {
            Address address = session.find(Address.class, id);
            if (address != null) {
                System.out.println("Address not found with id " + id);
            } else {
                System.out.println("Address found with id  " + id);
            }
            return address;
        }
    }


    @Override
    public void update(Long id, Address address) {
        try (Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            Address address1 = session.find(Address.class, id);
            if (address1 != null) {
                address1.setCity(address.getCity());
                address1.setRegion(address.getRegion());
                address1.setStreet(address.getStreet());
                session.merge(address1);
                System.out.println("Address updated successfully");
            }else  {
                System.out.println("Address not found with id " + id);
            }
            session.getTransaction().commit();
        }catch(HibernateException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            Address address = session.find(Address.class, id);
            if (address != null) {
                session.remove(address);
            }else  {
                System.out.println("Address not found with id " + id);
            }
            session.getTransaction().commit();
        }catch(HibernateException e) {
            System.out.println(e.getMessage());
        }
    }
}
