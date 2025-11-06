package java19.service;

import java19.Entity.Address;
import java19.Entity.Agency;
import java19.dao.AddressDao;

import java.rmi.Remote;
import java.util.List;
import java.util.Map;

public interface AddressService extends AddressDao {
    List<Address> getAll();
    Address getById(Long id);
    void update(Long id,Address address);
    void delete(Long id);
    void printAllAddressesWithAgency();
    long countAgenciesByCity(String city);
    Map<String, List<Agency>> groupAgenciesByRegion();
}
