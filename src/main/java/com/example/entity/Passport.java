package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Setter
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer passId;
    private String state;
    private String country;
    private Integer validity;
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name="arpan",referencedColumnName = "pid")
    private Person person;
}
