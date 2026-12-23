# CarePoint — Hospital Appointment & Patient Management

## Requirements
- JDK 25
- Maven 3.9+
- MySQL 8+
- VS Code with Extension Pack for Java and Spring Boot Extension Pack

## Database setup
Create the database in MySQL Workbench:
```sql
CREATE DATABASE carepoint_db;
```
Set your MySQL username and password in `src/main/resources/application.properties`.

## Run
Open the `CarePoint` folder (the folder containing `pom.xml`) in VS Code and run:
```bash
mvn spring-boot:run
```
Open `http://localhost:8080`.

## Demo administrator login
- Username: `admin`
- Password: `ChangeMe@2026`
Change this password before using the app beyond a local demo.

## Patient features
- Patients can view appointments by entering the mobile number used at booking. No OTP or SMS service is used.
- The booking page requests current doctor/date availability from the Spring Boot backend and database.
- The backend checks doctor availability and confirms the slot is still free before saving the appointment.
- The database unique constraint provides an additional duplicate-slot safeguard.

## Important security note
Phone-number-only appointment lookup does not prove the person owns that number. Anyone who knows a patient's number may be able to view their appointment details. This is suitable only for a classroom/demo project with test data, not real patient information. Use verified authentication and proper access controls before any real deployment.
