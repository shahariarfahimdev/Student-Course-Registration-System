-- Separate local demo database; does not change the original course database.
CREATE DATABASE IF NOT EXISTS course_registration;
USE course_registration;
CREATE TABLE IF NOT EXISTS Students (studentID VARCHAR(20) PRIMARY KEY, studentName VARCHAR(100) NOT NULL);
CREATE TABLE IF NOT EXISTS Course (courseID VARCHAR(20) PRIMARY KEY, title VARCHAR(100) NOT NULL);
CREATE TABLE IF NOT EXISTS Enrollment (studentID VARCHAR(20) NOT NULL, courseID VARCHAR(20) NOT NULL, enrolledAt DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, PRIMARY KEY(studentID, courseID), FOREIGN KEY(studentID) REFERENCES Students(studentID), FOREIGN KEY(courseID) REFERENCES Course(courseID));
INSERT IGNORE INTO Students VALUES ('STU1001','Demo Student'),('STU1002','Sample Student');
INSERT IGNORE INTO Course VALUES ('CST3613','Application Development'),('CST3650','Data Structures'),('CST3519','Advanced Web Client Technology'),('CST4701','Game Programming');
INSERT IGNORE INTO Enrollment (studentID,courseID) VALUES ('STU1001','CST3650');
