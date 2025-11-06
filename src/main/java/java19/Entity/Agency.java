package java19.Entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agencies")

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;

    @Column(length = 13)
    String phoneNumber;
//    oneToOne Bi
    @OneToOne(mappedBy = "agency", cascade = CascadeType.ALL)
    Address address;
//    ManyToMany Bi
    @ManyToMany(mappedBy = "agencies", cascade = {CascadeType.MERGE,CascadeType.PERSIST})
    List<Owner> owners = new ArrayList<>();
//    OneToMany Uni
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "agency_id")
    List<Rent_info> rent_info = new ArrayList<>();


    public Agency(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {

            if (phoneNumber != null && !phoneNumber.startsWith("+996")) {
                this.phoneNumber = "+996" + phoneNumber;
            } else {
                this.phoneNumber = phoneNumber;
            }
    }
}
