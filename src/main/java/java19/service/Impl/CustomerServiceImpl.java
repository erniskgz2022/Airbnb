package java19.service.Impl;

import java19.Entity.Customer;
import java19.dao.GenericDao;
import java19.dao.Impl.CustomerDaoImpl;
import java19.service.CustomerService;
import java19.service.GenericService;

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

    }
    @Override
    public void rentHouse(Long customerId, Long houseId, Long agencyId, LocalDate checkIn, LocalDate checkOut) {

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
