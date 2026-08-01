package com.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
@Table(name="appointments")
public class Appointment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private LocalDate date;


    @ManyToOne
    @JoinColumn(name="doctor_id")
    private Doctor doctor;


    @ManyToOne
    @JoinColumn(name="patient_id")
    private Patient patient;



    public Appointment(){
    }


    public Appointment(LocalDate date, Doctor doctor, Patient patient){

        this.date = date;
        this.doctor = doctor;
        this.patient = patient;

    }


    public int getId() {
        return id;
    }


    public LocalDate getDate() {
        return date;
    }


    public Doctor getDoctor() {
        return doctor;
    }


    public Patient getPatient() {
        return patient;
    }



    @Override
    public String toString() {

        return "Appointment{" +
                "id=" + id +
                ", date=" + date +
                ", doctor=" + doctor.getName() +
                ", patient=" + patient.getName() +
                '}';

    }
}