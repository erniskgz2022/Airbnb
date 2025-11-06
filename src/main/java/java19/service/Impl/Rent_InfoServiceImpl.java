package java19.service.Impl;

import java19.Entity.Rent_info;
import java19.service.Rent_Info;
import java19.util.Util;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class Rent_InfoServiceImpl implements Rent_Info {

    @Override
    public List<Rent_info> getRentInfoByCheckOutBetween(LocalDate start, LocalDate end) {
        try (Session session = Util.getSession().openSession()) {
            List<Rent_info> rentInfos = session
                    .createQuery("from Rent_info where checkOut between :start and :end", Rent_info.class)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .list();

            for (Rent_info r : rentInfos) {
                System.out.println("Rent ID: " + r.getId() +
                        ", CheckIn: " + r.getCheckIn() +
                        ", CheckOut: " + r.getCheckOut());
            }
            return rentInfos;
        }
    }

    @Override
    public long countCurrentlyRentedHousesByAgency(Long agencyId) {
        try (Session session = Util.getSession().openSession()) {
            LocalDate today = LocalDate.now();

            Long count = session.createQuery(
                            "select count(r.id) from Rent_info r " +
                                    "join r.owner o join o.agencies a " +
                                    "where a.id = :id and :today between r.checkIn and r.checkOut",
                            Long.class)
                    .setParameter("id", agencyId)
                    .setParameter("today", today)
                    .getSingleResult();

            System.out.println("Agency ID " + agencyId + " has " + count + " rented house(s) today.");
            return count;
        }
    };

}
