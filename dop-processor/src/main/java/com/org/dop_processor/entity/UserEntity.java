package com.org.dop_processor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private long id;
    @Column(name="name")
    private String name;
    @Column(name = "username", unique = true)
    private String Username;
    @Column(name="email")
    private String email;
    @Column(name="address")
    private String address;
    @Column(name="phone")
    private String Phone;
    @Column(name="website")
    private String website;
    @Column(name="company")
    private String company;

}
