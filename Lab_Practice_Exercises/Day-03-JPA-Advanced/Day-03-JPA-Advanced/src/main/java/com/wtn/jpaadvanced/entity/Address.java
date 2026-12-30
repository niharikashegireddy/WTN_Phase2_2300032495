package com.wtn.jpaadvanced.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Address {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    private String street;
    private String city;
    private String state;
    @JsonIgnore
    @OneToOne(mappedBy = "address")
    private Student student;

    public Address() {}
    public Address(String street, String city, String state) {
        this.street = street; this.city = city; this.state = state;
    }
    public Long getAddressId() { return addressId; }
    public void setAddressId(Long addressId) { this.addressId = addressId; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}
