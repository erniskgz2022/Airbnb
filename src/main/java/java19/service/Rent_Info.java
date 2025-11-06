package java19.service;

import java19.Entity.Rent_info;

import java.time.LocalDate;
import java.util.List;

public interface Rent_Info {
    public List<Rent_info> getRentInfoByCheckOutBetween(LocalDate start, LocalDate end);
    public long countCurrentlyRentedHousesByAgency(Long agencyId);
}
