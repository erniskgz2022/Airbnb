package java19.dao;

import java19.Entity.Address;

import java.util.List;

public interface AddressDao {
    List<Address> getAll();
    Address getById(Long id);
    void update(Long id,Address address);
    void delete(Long id);
}
