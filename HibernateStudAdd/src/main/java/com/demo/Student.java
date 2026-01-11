package com.demo;

import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50)
    private String name;

    @Column(length = 50)
    private String email;

    private int age;

    @Column(length = 50)
    private String dept;

    @OneToOne
    @JoinColumn(name = "address_id")
    private Address address;

    // Mandatory default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String email, int age, String dept, Address address) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.dept = dept;
        this.address = address;
    }

    // Getters (Hibernate needs them)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }
}
