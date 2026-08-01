package com.hospital.dao;

import com.hospital.entity.*;
import com.hospital.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;


public class HospitalDAO {


    // Add Doctor
    public void addDoctor(Doctor doctor) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(doctor);
            session.flush();
            transaction.commit();

            System.out.println("Doctor added successfully");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();
        }
    }



    // Add Patient
    public void addPatient(Patient patient) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(patient);
            session.flush();
            transaction.commit();

            System.out.println("Patient added successfully");

        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();
        }
    }



    // Schedule Appointment
    public void scheduleAppointment(int doctorId, int patientId, LocalDate date) {


        Transaction transaction = null;


        try (Session session = HibernateUtil.getSessionFactory().openSession()) {


            transaction = session.beginTransaction();


            Doctor doctor = session.get(Doctor.class, doctorId);

            Patient patient = session.get(Patient.class, patientId);



            if (doctor == null) {

                System.out.println("Invalid Doctor ID");
                return;

            }



            if (patient == null) {

                System.out.println("Invalid Patient ID");
                return;

            }



            List<Appointment> existing =
                    session.createQuery(
                                    "from Appointment where doctor.id=:doctorId and patient.id=:patientId and date=:date",
                                    Appointment.class)

                            .setParameter("doctorId", doctorId)
                            .setParameter("patientId", patientId)
                            .setParameter("date", date)
                            .list();



            if (!existing.isEmpty()) {

                System.out.println("Duplicate Appointment");
                return;

            }



            Appointment appointment =
                    new Appointment(date, doctor, patient);



            session.persist(appointment);


            transaction.commit();


            System.out.println("Appointment scheduled successfully");


        } catch (Exception e) {

            if (transaction != null)
                transaction.rollback();

            e.printStackTrace();

        }

    }




    // View Appointments
    public void viewAppointments() {


        try (Session session = HibernateUtil.getSessionFactory().openSession()) {


            List<Appointment> appointments =
                    session.createQuery(
                                    "from Appointment",
                                    Appointment.class)
                            .list();



            for (Appointment appointment : appointments) {

                System.out.println(appointment);

            }

        }

    }





    // Delete Appointment
    public void deleteAppointment(int id) {


        Transaction transaction = null;


        try (Session session = HibernateUtil.getSessionFactory().openSession()) {


            transaction = session.beginTransaction();



            Appointment appointment =
                    session.get(Appointment.class, id);



            if (appointment == null) {

                System.out.println("Appointment not found");
                return;

            }



            session.remove(appointment);



            transaction.commit();



            System.out.println("Appointment deleted successfully");


        } catch (Exception e) {


            if (transaction != null)
                transaction.rollback();


            e.printStackTrace();

        }

    }




    // Cascade Delete Doctor
    public void deleteDoctor(int doctorId) {


        Transaction transaction = null;


        try(Session session = HibernateUtil.getSessionFactory().openSession()) {


            transaction = session.beginTransaction();


            Doctor doctor =
                    session.get(Doctor.class, doctorId);



            if(doctor == null) {

                System.out.println("Doctor not found");
                return;

            }



            session.remove(doctor);



            transaction.commit();



            System.out.println("Doctor deleted with appointments (Cascade)");



        }
        catch(Exception e) {


            if(transaction != null)
                transaction.rollback();


            e.printStackTrace();

        }

    }





    // Cascade Delete Patient
    public void deletePatient(int patientId) {


        Transaction transaction = null;


        try(Session session = HibernateUtil.getSessionFactory().openSession()) {


            transaction = session.beginTransaction();



            Patient patient =
                    session.get(Patient.class, patientId);



            if(patient == null) {

                System.out.println("Patient not found");
                return;

            }



            session.remove(patient);



            transaction.commit();



            System.out.println("Patient deleted with appointments (Cascade)");



        }
        catch(Exception e) {


            if(transaction != null)
                transaction.rollback();


            e.printStackTrace();

        }

    }


}