package java19.service.Impl;

import java19.Entity.Address;
import java19.Entity.Agency;
import java19.dao.GenericDao;
import java19.dao.Impl.AgencyDaoImpl;
import java19.service.AgencyService;
import java19.service.GenericService;
import java19.util.Util;
import org.hibernate.Session;

import java.util.List;

public class AgencyServiceImpl implements GenericService<Agency>, AgencyService {
    private final GenericDao<Agency>  agencyDao = new AgencyDaoImpl();
    @Override
    public void create(Agency agency) {
        agencyDao.create(agency);
    }

    @Override
    public List<Agency> getAll() {
        return agencyDao.getAll();
    }

    @Override
    public Agency findById(Long id) {
        return agencyDao.findById(id);
    }

    @Override
    public void update(Long id, Agency agency) {
        agencyDao.update(id, agency);
    }

    @Override
    public void delete(Long id) {
        agencyDao.delete(id);
    }
    @Override
    public void createAgencyWithAddress(Agency agency, Address address) {
        try (Session session = Util.getSession().openSession()){
            session.beginTransaction();
            if (agency.getAddress() != null) {
                agency.getAddress().setAgency(agency);
            }
            session.persist(agency);
            session.getTransaction().commit();
            System.out.println("Agency has been created");
        }catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteAgencyWithRelations(Long id) {
        try (Session session = Util.getSession().openSession()) {
            session.beginTransaction();

            Agency agency = session.find(Agency.class, id);
            if (agency != null) {
                session.remove(agency);
                System.out.println("Agency has been removed");
            } else {
                System.out.println("Agency found with no id");
            }
            session.getTransaction().commit();
        }
    }
}
