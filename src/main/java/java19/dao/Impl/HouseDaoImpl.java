package java19.dao.Impl;

import java19.Entity.House;
import java19.dao.GenericDao;
import java19.util.Util;
import org.hibernate.Session;

import java.util.List;

public class HouseDaoImpl implements GenericDao<House> {
    @Override
    public void create(House house) {
        try(Session session = Util.getSession().openSession()) {
            session.beginTransaction();
            session.persist(house);
            session.getTransaction().commit();
     }
    }

    @Override
    public List<House> getAll() {
        try(Session session = Util.getSession().openSession()) {
            return session.createQuery("from House", House.class).list();
        }
    }

    @Override
    public House findById(Long id) {
        try(Session session = Util.getSession().openSession()) {
            House house = session.find(House.class, id);
            if (house != null) {
                System.out.println("House not found");
            } else {
                System.out.println("House  found");
            }
            return house;
        }
    }

    @Override
    public void update(Long id, House house) {
        try(Session session = Util.getSession().openSession()) {
            House house1 = session.find(House.class, id);
            if (house1 != null) {
                house1.setHouseType(house.getHouseType());
                house1.setPrice(house.getPrice());
                house1.setRoom(house.getRoom());
                house1.setAddress(house.getAddress());
                house1.setFurniture(true);
                session.merge(house1);
                System.out.println("House updated");
            }
        }
    }

    @Override
    public void delete(Long id) {
        try(Session session = Util.getSession().openSession()) {
            House house = session.find(House.class, id);
            if (house != null) {
                session.remove(house);
                System.out.println("House deleted");
            }else {
                System.out.println("House not found");
            }
            session.getTransaction().commit();
        }
    }
}
