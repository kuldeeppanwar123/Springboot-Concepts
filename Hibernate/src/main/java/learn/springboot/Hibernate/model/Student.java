package learn.springboot.Hibernate.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer age;
    private String email;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentage;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    private LocalDate dateOfBirth;

    private LocalDateTime createdAt;

    @Convert(converter = BooleanToStringConvertor.class)
    private Boolean isMonitor;

    @Lob
    private String profileDesc;

    @Transient
    private String displayName;

    @Embedded
    @AttributeOverride(name = "houseNo", column = @Column(name = "current_house_no"))
    @AttributeOverride(name = "street", column = @Column(name = "current_street"))
    @AttributeOverride(name = "city", column = @Column(name = "current_city"))
    @AttributeOverride(name = "state", column = @Column(name = "current_state"))
    @AttributeOverride(name = "pincode", column = @Column(name = "current_pincode"))
    private Address currentAddress;

    @Embedded
    @AttributeOverride(name = "houseNo", column = @Column(name = "permanent_house_no"))
    @AttributeOverride(name = "street", column = @Column(name = "permanent_street"))
    @AttributeOverride(name = "city", column = @Column(name = "permanent_city"))
    @AttributeOverride(name = "state", column = @Column(name = "permanent_state"))
    @AttributeOverride(name = "pincode", column = @Column(name = "permanent_pincode"))
    private Address permanentAddress;

    @ElementCollection
    @CollectionTable(
        name = "student_skills",
        joinColumns = @JoinColumn(name = "student_id")
    )
    private Set<String> skills;
}
