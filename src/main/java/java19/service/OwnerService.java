package java19.service;

import java19.Entity.Agency;
import java19.Entity.House;
import java19.Entity.Owner;

import java.util.List;

public interface OwnerService {
     void createOwnerWithHouse(Owner owner, House house);
     void assignHouseToAgency(Long ownerId, Long agencyId);
     void  deleteOwner(Long ownerId);
     List<Owner> getOwnersByAgencyId(Long agencyId);
     void printAllOwnerNamesAndAges();
}
