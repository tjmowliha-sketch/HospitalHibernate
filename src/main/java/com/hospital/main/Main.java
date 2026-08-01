package com.hospital.main;


import com.hospital.dao.HospitalDAO;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;

import java.time.LocalDate;


public class Main {


    public static void main(String[] args) {


        HospitalDAO dao = new HospitalDAO();



        Doctor doctor1 =
                new Doctor("Dr. Kumar","Cardiologist");


        Doctor doctor2 =
                new Doctor("Dr. Priya","Neurologist");



        dao.addDoctor(doctor1);

        dao.addDoctor(doctor2);



        Patient patient1 =
                new Patient("Arun",25,"9876543210");


        Patient patient2 =
                new Patient("Mohan",30,"9123456780");



        dao.addPatient(patient1);

        dao.addPatient(patient2);



        // Use the generated IDs

        dao.scheduleAppointment(
                doctor1.getId(),
                patient1.getId(),
                LocalDate.of(2026,8,5)
        );



        // Duplicate test

        dao.scheduleAppointment(
                doctor1.getId(),
                patient1.getId(),
                LocalDate.of(2026,8,5)
        );



        // Invalid doctor test

        dao.scheduleAppointment(
                999,
                patient1.getId(),
                LocalDate.of(2026,8,6)
        );



        // Invalid patient test

        dao.scheduleAppointment(
                doctor1.getId(),
                999,
                LocalDate.of(2026,8,7)
        );



        System.out.println("\n--- All Appointments ---");

        dao.viewAppointments();



        System.out.println("\n--- Delete Appointment ---");

        dao.deleteAppointment(1);



        System.out.println("\n--- Cascade Delete Doctor ---");

        dao.deleteDoctor(doctor1.getId());



        System.out.println("\n--- Remaining Appointments ---");

        dao.viewAppointments();


    }

}