package java19.dao.Impl;
import java19.Entity.Agency;
import java19.dao.GenericDao;
import java19.util.Util;
import org.hibernate.Session;

import java.util.List;

public class AgencyDaoImpl implements GenericDao<Agency> {
    @Override
    public void create(Agency agency) {
            Session session = Util.getSession().openSession();
            session.beginTransaction();
            session.persist(agency);
            session.getTransaction().commit();
            session.close();
    }

    @Override
    public List<Agency> getAll() {
        try(Session session = Util.getSession().openSession()) {
            return session.createQuery("from Agency", Agency.class).list();
        }
    }

    @Override
    public Agency findById(Long id) {
        try(Session session = Util.getSession().openSession()) {
            Agency agency = session.find(Agency.class, id);
            if (agency != null) {
                System.out.println("Agency found with id: " + id);
            }else {
                System.out.println("Agencies  " + agency.getName());
            }
            return agency;
        }

    }

    @Override
    public void update(Long id, Agency agency) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            Agency agency1 = session.find(Agency.class, id);
            if (agency1 != null) {
                agency1.setName(agency.getName());
                agency1.setPhoneNumber(agency.getPhoneNumber());
                agency1.setAddress(agency.getAddress());
                session.merge(agency1);
                System.out.println("Agency updated ");
            }else {
                System.out.println("Agency not found with id: " + id);
            }
            session.getTransaction().commit();
        }catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            Agency agency = session.find(Agency.class, id);
            if (agency != null) {
                session.remove(agency);
                System.out.println("Agency deleted");
            }else {
                System.out.println("Agency not found with id: " + id);
            }
            session.getTransaction().commit();
        }catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
