# Student Course Registration System

A JavaFX desktop application adapted from my CST 3613 coursework, using Java, JDBC and MySQL to manage course enrollment.

## Features
- Student lookup and database login
- View registered and available courses
- Enroll in courses and drop courses with confirmation
- Prepared SQL statements and relational database constraints

## Run locally
1. Install JDK 21, Maven and MySQL Server.
2. Execute `database/setup.sql` in MySQL Workbench on your local server.
3. Run `mvn clean javafx:run` from the repository root.
4. Enter your local MySQL account credentials and fictional student ID `STU1001` or `STU1002`.

The demo uses `localhost:3306/course_registration`. No college database credentials or real student data are included. This educational application uses student IDs for record selection, not production-grade student authentication.

The original coursework application was demonstrated against its database; the portable demo edition requires local integration testing. JavaFX runs locally, not on GitHub Pages.
