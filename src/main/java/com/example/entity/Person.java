package com.example.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer pid;
    private String name;
    private String address;
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY,mappedBy = "person")
    @ToString.Exclude // this helps avoiding the circular refference
    private Passport passport;
}
