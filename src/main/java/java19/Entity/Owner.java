package java19.Entity;

import jakarta.persistence.*;
import java19.enums.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "owners")

//Lombok
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String firstName;
    String lastName;
    @Column(unique = true)
    String email;
    Date dateOfBirth;
    Gender gender;
//    ManyToOne Bi
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    List<House> houses = new ArrayList<>();
//    ManyToOne Bi
    @OneToMany(mappedBy =  "owner", cascade = CascadeType.ALL)
    List<Rent_info> rents = new ArrayList<>();
//    ManyToMany Bi
    @ManyToMany
    @JoinTable(
            name = "agency_owners",
            joinColumns = @JoinColumn(name = "owner_id"),
            inverseJoinColumns = @JoinColumn(name = "agency_id")
    )
    List<Agency> agencies = new ArrayList<>();

    public Owner(String firstName, String lastName, String email, Date dateOfBirth, Gender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }
}
