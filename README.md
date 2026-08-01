# 🏥 Hospital Management System using Hibernate

A Java-based Hospital Management System developed using **Hibernate ORM**, **MySQL**, and **Maven**. This project demonstrates CRUD operations, entity relationships, and database management using Hibernate.

## 📌 Features

* Add new doctors
* Add new patients
* Schedule appointments
* View all appointments
* Prevent duplicate appointments
* Validate invalid doctor IDs
* Validate invalid patient IDs
* Delete appointments
* Cascade delete support for doctors and their appointments

## 🛠️ Technologies Used

* Java 21
* Hibernate ORM 6
* MySQL
* Maven
* IntelliJ IDEA

## 📂 Project Structure

```
HospitalHibernate
│── src
│   ├── main
│   │   ├── java
│   │   │   └── com.hospital
│   │   │       ├── entity
│   │   │       ├── dao
│   │   │       ├── util
│   │   │       └── main
│   │   └── resources
│   │       └── hibernate.cfg.xml
│── pom.xml
│── README.md
```

## ⚙️ Database

Database Name:

```
hospital_db
```

Hibernate automatically creates the required tables:

* doctors
* patients
* appointments

## ▶️ How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure MySQL and create the `hospital_db` database.
4. Update the database username and password in `hibernate.cfg.xml`.
5. Reload the Maven project.
6. Run `Main.java`.

## ✅ Functional Requirements

* Add Doctors
* Add Patients
* Schedule Appointments
* View Appointments

## ✅ Submission Test Cases Covered

* Invalid Doctor
* Invalid Patient
* Duplicate Appointment
* Appointment Deletion
* Cascade Validation

## 📷 Sample Output

```text
Doctor added successfully
Patient added successfully
Appointment scheduled successfully
Duplicate Appointment
Invalid Doctor ID
Invalid Patient ID
Appointment deleted successfully
Doctor deleted with appointments (Cascade)
```

## 👩‍💻 Author

Mowliha TJ
Computer Science and Engineering

