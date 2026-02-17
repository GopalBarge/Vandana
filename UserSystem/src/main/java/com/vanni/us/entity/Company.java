package com.vanni.us.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String industry;

    private String registrationNumber;

    private String website;

    private Integer employeeCount;

    // Inverse side
    @OneToMany(mappedBy = "company")
    @Builder.Default
    private List<User> users = new ArrayList<>();
}
