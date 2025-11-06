package java19.Entity;

import jakarta.persistence.*;
import java19.enums.FamilyStatus;
import java19.enums.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "customers")

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String firstName;
    String lastName;
    String email;
    Date dateOfBirth;
    Gender gender;
    String nationality;
    FamilyStatus familyStatus;
//    ManyToOne Bi
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    List<Rent_info>  rent_infos = new ArrayList<>();

    public Customer(String firstName, String lastName, String email, Date dateOfBirth, Gender gender, String nationality, FamilyStatus familyStatus) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.nationality = nationality;
        this.familyStatus = familyStatus;
    }

    public Customer(String ernis, String turgunbaiUulu, Date date, Gender gender) {
    }
}
