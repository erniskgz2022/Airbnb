package java19.service;

import java19.Entity.Address;
import java19.Entity.Agency;

public interface AgencyService {
    void createAgencyWithAddress(Agency agency, Address address);
    void deleteAgencyWithRelations(Long id);
}
