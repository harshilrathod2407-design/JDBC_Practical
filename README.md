JDBC Practical - Appointment Scheduling System

Introduction

This project demonstrates Java Database Connectivity (JDBC) using MySQL. It contains two Java programs that allow users to enter and store hospital appointment details in a MySQL database.

Programs

1. Normal Statement Connectivity

- Uses the Statement interface.
- Connects Java to a MySQL database.
- Inserts appointment details into the database.
- Provides Schedule and Reset buttons.

2. PreparedStatement Connectivity

- Uses the PreparedStatement interface.
- Uses parameterized SQL queries.
- Inserts appointment details into the MySQL database.
- Provides Schedule and Reset buttons.

Application Features

- Patient Name
- Department
- Visit Date
- Visit Time
- Room Number
- Schedule Appointment
- Reset Form

Database Details

Database Name: registration
Table Name: info
Username: root
Database: MySQL

Table Columns

- patient_name
- department
- visitdate
- visittime
- roomno

Technologies Used

- Java
- Java Swing
- JDBC
- MySQL

Files Included

1. AppointmentStatement.java
2. AppointmentPreparedStatement.java

Purpose

The purpose of this practical is to understand database connectivity in Java and learn the difference between Statement and PreparedStatement.
