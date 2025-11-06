package java19.Entity;

import jakarta.persistence.*;
import java19.enums.HouseType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Entity
@Table(name = "houses")

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    HouseType houseType;
    BigDecimal price;
    Double rating;
    String description;
    int room;
    boolean furniture;
//    ManyToOne Bi
    @ManyToOne
    @JoinColumn(name = "owner_id")
    Owner owner;
//    OneToOne Uni
    @OneToOne()
    @JoinColumn(name = "address_id")
    Address address;
    @OneToOne
//    OneToOne Bi
    @JoinColumn(name = "rent_info_id")
    private Rent_info rentInfo;

    public House(HouseType houseType, BigDecimal price, Double rating, String description, int room, boolean furniture) {
        this.houseType = houseType;
        this.price = price;
        this.rating = rating;
        this.description = description;
        this.room = room;
        this.furniture = furniture;
    }

    public House() {
    }

    public House(Object o, HouseType houseType, BigDecimal bigDecimal, double v, String centerApartment, int i, boolean b) {
    }
}
