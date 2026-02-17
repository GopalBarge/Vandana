package com.vanni.us.entity;

import com.vanni.us.constants.Gender;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic fields
    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private Integer age;

    private Boolean active;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private LocalDateTime createdAt;

    // 🔹 OneToOne with Address
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    // 🔹 ManyToOne with Company
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;

    // 🔹 OneToMany with Orders
    @OneToMany(mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<Order> orders = new ArrayList<>();

    // 🔹 ManyToMany with Roles
    @ManyToMany
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    // 🔹 ElementCollection (simple collection)
    @ElementCollection
    @CollectionTable(name = "user_phone_numbers",
            joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "phone_number")
    @Builder.Default
    private Set<String> phoneNumbers = new HashSet<>();
}

