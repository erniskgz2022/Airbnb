package java19;
import java19.Entity.*;
import java19.enums.Gender;
import java19.service.Impl.*;
import java.time.LocalDate;
import java.util.Date;

public class App
{
    public static void main( String[] args )
    {
        AgencyServiceImpl agencyService = new AgencyServiceImpl();
        AddressServiceImpl addressService = new AddressServiceImpl();
        CustomerServiceImpl customerService = new CustomerServiceImpl();
        OwnerServiceImpl ownerService = new OwnerServiceImpl();
//        HouseServiceImpl houseService = new HouseServiceImpl();
        Rent_InfoServiceImpl rentService = new Rent_InfoServiceImpl();

        System.out.println("========== AGENCY ==========");
        Agency agency1 = new Agency("BestHomes", "700123456");
        Address address1 = new Address("Bishkek", "Chui", "Manas st. 10");
        agencyService.createAgencyWithAddress(agency1, address1);

        Agency agency2 = new Agency("EliteEstate", "550654321");
        Address address2 = new Address("Osh", "Osh Region", "Kurmanjan Datka 33");
        agencyService.createAgencyWithAddress(agency2, address2);

        System.out.println("\n========== ADDRESS ==========");
        addressService.printAllAddressesWithAgency();
        addressService.countAgenciesByCity("Bishkek");
        addressService.groupAgenciesByRegion();

        System.out.println("\n========== OWNER ==========");
        Owner owner1 = new Owner("Asan", "Uulu", "asan@gmail.com", new Date(90, 5, 10), Gender.MALE);
        Owner owner2 = new Owner("Aigerim", "Kydyrova", "aigerim@gmail.com", new Date(105, 3, 20), Gender.FEMALE);
        ownerService.createOwnerWithHouse(owner1, null);
        ownerService.createOwnerWithHouse(owner2, null);
        ownerService.assignHouseToAgency(owner1.getId(), agency1.getId());
        ownerService.assignHouseToAgency(owner2.getId(), agency2.getId());
        ownerService.printAllOwnerNamesAndAges();



        System.out.println("\n========== CUSTOMER ==========");
        Customer customer1 = new Customer("Ernis", "Turgunbai uulu", new Date(103, 1, 25), Gender.MALE);
        customerService.create(customer1);


        Customer customer2 = new Customer("Aliya", "Bekova", new Date(101, 5, 5), Gender.FEMALE);
//        customerService.createCustomerWithRent(customer2, house1.getId(), agency1.getId(),
//                LocalDate.of(2025, 1, 15), LocalDate.of(2025, 3, 15));

//        customerService.rentHouse(customer1.getId(), house2.getId(), agency2.getId(),
//                LocalDate.of(2025, 4, 10), LocalDate.of(2025, 6, 10));

        System.out.println("\n========== RENT INFO ==========");
        rentService.getRentInfoByCheckOutBetween(
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 12, 31)
        );

        rentService.countCurrentlyRentedHousesByAgency(agency1.getId());

        System.out.println("\n========== PROJECT END ==========");
    }
}
