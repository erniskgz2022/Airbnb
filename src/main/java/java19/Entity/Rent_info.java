package java19.Entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Date;
@Entity
@Table(name = "rent_info")

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Rent_info {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    LocalDate checkIn;
    LocalDate checkOut;
//    ManyToOne Bi
    @ManyToOne()
    @JoinColumn(name = "customer_id")
    Customer customer;
//    ManyToOne Bi
    @ManyToOne()
    @JoinColumn(name = "owner_id")
    Owner owner;
//    OneToOne Bi
    @ManyToOne()
    @JoinColumn(name = "house_id")
    House house;

    public Rent_info(LocalDate checkIn, LocalDate checkOut) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }


}
