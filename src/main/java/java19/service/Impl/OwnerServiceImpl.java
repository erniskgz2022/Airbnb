package java19.service.Impl;

import java19.Entity.Agency;
import java19.Entity.House;
import java19.Entity.Owner;
import java19.Entity.Rent_info;
import java19.dao.GenericDao;
import java19.dao.Impl.OwnerDaoImpl;
import java19.service.GenericService;
import java19.service.OwnerService;
import java19.util.Util;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class OwnerServiceImpl implements GenericService<Owner>, OwnerService {
    private final GenericDao<Owner> genericDao = new OwnerDaoImpl();

    @Override
    public void create(Owner owner) {
        genericDao.create(owner);
    }

    @Override
    public List<Owner> getAll() {
        return genericDao.getAll();
    }

    @Override
    public Owner findById(Long id) {
        return genericDao.findById(id);
    }

    @Override
    public void update(Long id, Owner owner) {
        genericDao.update(id, owner);
    }

    @Override
    public void delete(Long id) {
        genericDao.delete(id);
    }

    @Override
    public void createOwnerWithHouse(Owner owner, House house) {
        int age = LocalDate.now().getYear() - owner.getDateOfBirth().getYear();
        if (age < 18){
            System.out.println("Owner cannot be created! Under 18 years of age.");
        }

        try (Session session = Util.getSession().openSession())    {
            session.beginTransaction();
            owner.getHouses().add(house);
            house.setOwner(owner);
            session.persist(owner);
            session.getTransaction().commit();
            System.out.println("Owner and House successfully created!");

        }
    }

    @Override
    public void assignHouseToAgency(Long ownerId, Long agencyId) {
        try (Session session = Util.getSession().openSession()) {
            session.beginTransaction();

            Owner owner = session.find(Owner.class, ownerId);
            Agency agency = session.find(Agency.class, agencyId);
            if (owner == null || agency == null) {
                System.out.println("Owner and Agency not found!!!");
                return;
            }
            owner.getAgencies().add(agency);
            agency. getOwners().add(owner);
            session.getTransaction().commit();
            System.out.println("Owner has successfully joined the agency!");

        }
    }

    @Override
    public void deleteOwner(Long ownerId) {
        try (Session session = Util.getSession().openSession()) {
            session.beginTransaction();

            Owner owner = session.find(Owner.class, ownerId);
            if (owner == null) {
                System.out.println("Owner not found!!!");
                return;
            }

            if (owner.getHouses().isEmpty()) {
                session.remove(owner);
                System.out.println("🗑 Owner successfully deleted (no home).");
            } else {
                boolean canDelete = true;
                for (House h : owner.getHouses()) {
                    List<Rent_info> rents = session.createQuery(
                                    "from Rent_info r where r.house.id = :hid", Rent_info.class)
                            .setParameter("hid", h.getId())
                            .list();

                    for (Rent_info rent : rents) {
                        if (rent.getCheckOut().isAfter(LocalDate.now())) {
                            canDelete = false;
                            break;
                        }
                    }
                }

                if (canDelete) {
                    for (House h : owner.getHouses()) {
                        List<Rent_info> rents = session.createQuery(
                                        "from Rent_info r where r.house.id = :hid", Rent_info.class)
                                .setParameter("hid", h.getId())
                                .list();
                        rents.forEach(session::remove);
                        session.remove(h);
                    }
                    session.remove(owner);
                    System.out.println("Owner and his houses and rentals have been deleted.");
                } else {
                    System.out.println("Owner has an active lease — cannot be cancelled!");
                }
            }

            session.getTransaction().commit();
        }
    }

    @Override
    public List<Owner> getOwnersByAgencyId(Long agencyId) {
        try (Session session = Util.getSession().openSession()) {
            List<Owner> owners = session.createQuery("""
                    select o from Owner o
                    join o.agencies a
                    where a.id = :id
                    """, Owner.class)
                    .setParameter("id", agencyId)
                    .list();

            if (owners.isEmpty()) {
                System.out.println("This agency does not have an owner..");
            } else {
                System.out.println("Owners related to the agency:");
                owners.forEach(o ->
                        System.out.println(" " + o.getFirstName() + " " + o.getLastName()));
            }

            return owners;
        }
    }

    @Override
    public void printAllOwnerNamesAndAges() {
        try (Session session = Util.getSession().openSession()) {
            List<Owner> owners = session.createQuery("from Owner", Owner.class).list();
            if (owners.isEmpty()) {
                System.out.println("No owners found!");
            } else {
                owners.forEach(o -> {
                    int age = LocalDate.now().getYear() - o.getDateOfBirth().getYear();
                    System.out.println(" " + o.getFirstName() + " — " + age + " age");
                });
            }
        }
    }
}
