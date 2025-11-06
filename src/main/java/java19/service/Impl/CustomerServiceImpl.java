package java19.service.Impl;

import java19.Entity.Agency;
import java19.Entity.Customer;
import java19.Entity.House;
import java19.Entity.Rent_info;
import java19.dao.GenericDao;
import java19.dao.Impl.CustomerDaoImpl;
import java19.service.CustomerService;
import java19.service.GenericService;
import java19.util.Util;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class CustomerServiceImpl implements GenericService<Customer>,CustomerService {
    private final GenericDao<Customer> genericDao = new CustomerDaoImpl();
    @Override
    public void create(Customer customer) {
        genericDao.create(customer);
    }
    @Override
    public void createCustomerWithRent(Customer customer, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            House house = session.find(House.class, houseId);
            Agency agency = session.find(Agency.class, agencyId);

            if (house == null || agency == null) {
                System.out.println("House and agency not found!!!");
                return;
            }
            session.persist(customer);

            Rent_info rent1 = new Rent_info(checkIn, checkOut);
            rent1.setCustomer(customer);
            rent1.setHouse(house);
            rent1.setOwner(house.getOwner());

            agency.getRent_info().add(rent1);
            session.persist(agency);
            session.getTransaction().commit();
            System.out.println("Customer and rent created successfully!!!");
            }
    }
    @Override
    public void rentHouse(Long customerId, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            Customer customer = session.find(Customer.class, customerId);
            House house = session.find(House.class, houseId);
            Agency agency = session.find(Agency.class, agencyId);
            if (house == null || agency == null) {
                System.out.println("Customer,House and agency not found!!!");
                return;
            }

            Rent_info rent = new Rent_info(checkIn, checkOut);
            rent.setCustomer(customer);
            rent.setHouse(house);
            rent.setOwner(house.getOwner());
            agency.getRent_info().add(rent);
            session.persist(rent);

            session.getTransaction().commit();
            System.out.println("The house was successfully rented!");
        }
    }

    @Override
    public List<Customer> getAll() {
        return genericDao.getAll();
    }

    @Override
    public Customer findById(Long id) {
        return genericDao.findById(id);
    }

    @Override
    public void update(Long id, Customer customer) {
        genericDao.update(id, customer);
    }

    @Override
    public void delete(Long id) {
        genericDao.delete(id);
    }
}
