package com.hospital.entity;

import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name="patients")
public class Patient {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private String name;

    private int age;

    private String phone;



    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments;




    public Patient() {
    }



    public Patient(String name, int age, String phone) {

        this.name = name;
        this.age = age;
        this.phone = phone;

    }




    public int getId() {

        return id;

    }




    public void setId(int id) {

        this.id = id;

    }




    public String getName() {

        return name;

    }




    public void setName(String name) {

        this.name = name;

    }




    public int getAge() {

        return age;

    }




    public void setAge(int age) {

        this.age = age;

    }




    public String getPhone() {

        return phone;

    }




    public void setPhone(String phone) {

        this.phone = phone;

    }




    public List<Appointment> getAppointments() {

        return appointments;

    }




    public void setAppointments(List<Appointment> appointments) {

        this.appointments = appointments;

    }




    @Override
    public String toString() {

        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", phone='" + phone + '\'' +
                '}';

    }

}