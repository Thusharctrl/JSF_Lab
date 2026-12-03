package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Mobile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;
    int model;
    String os;
    String manufacturer;
    String country;

    public Mobile() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getModel() {
        return model;
    }

    public String getOs() {
        return os;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getCountry() {
        return country;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
