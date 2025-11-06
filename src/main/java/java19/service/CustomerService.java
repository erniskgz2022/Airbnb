package java19.service;

import java19.Entity.Customer;

import java.time.LocalDate;
import java.util.List;

public interface CustomerService{

    void createCustomerWithRent(Customer customer, Long houseId, Long agencyId,
                                LocalDate checkIn, LocalDate checkOut);

    void rentHouse(Long customerId, Long houseId, Long agencyId,
                   LocalDate checkIn, LocalDate checkOut);
}
