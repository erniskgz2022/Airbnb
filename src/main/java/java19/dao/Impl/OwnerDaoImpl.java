package java19.dao.Impl;

import java19.Entity.Owner;
import java19.dao.GenericDao;
import java19.util.Util;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class OwnerDaoImpl implements GenericDao<Owner> {
    @Override
    public void create(Owner owner) {
        int age = LocalDate.now().getYear() - owner.getDateOfBirth().getYear();
        if (age < 18) {
            System.out.println("Owner cannot be created! Under 18 years of age.");
            return;
        }
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            session.persist(owner);
            session.getTransaction().commit();
            System.out.println("Owner successfully created!");
        }
    }

    @Override
    public List<Owner> getAll() {
        try(Session session = Util.getSession().openSession()) {
            return session.createQuery("from Owner", Owner.class).list();
        }

    }

    @Override
    public Owner findById(Long id) {
        try (Session session = Util.getSession().openSession()) {
            Owner owner = session.find(Owner.class, id);
            if(owner == null) {
                System.out.println("Owner not found");
            }else  {
                System.out.println("Owner found");
            }
            return owner;
        }
    }

    @Override
    public void update(Long id, Owner owner) {
        try (Session session = Util.getSession().openSession()) {
            Owner owner1 = session.find(Owner.class, id);
            if(owner != null) {
                owner1.setFirstName(owner1.getFirstName());
                owner1.setLastName(owner1.getLastName());
                owner1.setEmail(owner1.getEmail());
                owner1.setDateOfBirth(owner1.getDateOfBirth());
                owner1.setGender(owner1.getGender());
                session.merge(owner1);
                System.out.println("Owner updated");
            }else  {
                System.out.println("Owner not found");
            }
            session.getTransaction().commit();
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = Util.getSession().openSession()) {
            Owner owner = session.find(Owner.class, id);
            if(owner != null) {
                session.remove(owner);
                System.out.println("Owner deleted");
            }else   {
                System.out.println("Owner not found");
            }
            session.getTransaction().commit();
        }
    }
}
