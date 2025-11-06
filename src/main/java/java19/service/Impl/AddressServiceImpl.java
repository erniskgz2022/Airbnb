package java19.service.Impl;

import java19.Entity.Address;
import java19.Entity.Agency;
import java19.dao.AddressDao;
import java19.dao.Impl.AddressDaoImpl;
import java19.service.AddressService;
import java19.util.Util;
import org.hibernate.Session;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddressServiceImpl implements AddressService {
    private final AddressDao addressDao = new AddressDaoImpl();
    @Override
    public List<Address> getAll() {
        return addressDao.getAll();
    }

    @Override
    public Address getById(Long id) {
        return addressDao.getById(id);
    }

    @Override
    public void update(Long id, Address address) {
        addressDao.update(id, address);
    }

    @Override
    public void delete(Long id) {
        addressDao.delete(id);
    }

    @Override
    public void printAllAddressesWithAgency() {
        try (Session session = Util.getSession().openSession()){
            List<Address> addresses = session.createQuery("from Address", Address.class).list();
            if(addresses.isEmpty()){
                System.out.println("There is no address with this id");
            }else {
                for(Address a : addresses){
                    System.out.println("House" + a.getCity() + ", " + a.getRegion() + ", " + a.getStreet() + ", "
                        + "Agency" + (a.getAgency() != null ? a.getAgency().getName() : "agency not found")
                    );
                }
            }

        }
    }

    @Override
    public long countAgenciesByCity(String city) {
        try (Session session = Util.getSession().openSession()) {
            Long count = session.createQuery("""
                                select count(a) from Agency as a
                                join a.address  ad 
                                where lower(ad.city) like lower(:city)
                    """, Long.class).setParameter("city", city).getSingleResult();
            System.out.println("City ' " + city + "' count : " + count);
            return count;
        }
    }

    @Override
    public Map<String, List<Agency>> groupAgenciesByRegion() {
        try (Session session = Util.getSession().openSession()) {
            List<Agency> agencies = session.createQuery("from Agency", Agency.class).list();
            Map<String, List<Agency>> grouped = agencies.stream()
                    .collect(Collectors.groupingBy(a -> a.getAddress().getRegion()));
            grouped.forEach((region, list) -> {
                System.out.println("Region: " + region);
                list.forEach(agency -> System.out.println(" -> " + agency.getName()));
            });
            return grouped;
        }
    }
}
