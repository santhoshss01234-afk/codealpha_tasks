# Student Grade Tracker

A beginner-friendly Java console application for managing student academic records. This project demonstrates core Object-Oriented Programming concepts, file handling, validation, and simple data analysis for a classroom environment.

## Project Description

The Student Grade Tracker allows users to add, search, update, and remove student records. Each student has a unique ID, name, department, and marks for five subjects. The application automatically calculates total marks, average, percentage, and grade, making it suitable for academic record tracking.

## Features

- Add new student records
- Validate student ID and subject marks
- Search students by ID or name
- Update student name, department, and marks
- Delete student records
- Display all student records in a formatted table
- Calculate class statistics
- Identify the topper
- Save and load data from a file named `students.txt`
- Console-based menu interface

## Technologies Used

- Java 17+
- VS Code
- Standard Java libraries only
- File I/O using BufferedReader and BufferedWriter

## OOP Concepts Used

- Encapsulation
- Classes and objects
- Constructors
- Getters and setters
- Methods for business logic
- Separation of concerns across multiple classes

## Project Structure

StudentGradeTracker/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── GradeTracker.java
│   └── FileManager.java
├── data/
│   └── students.txt
├── README.md
└── .gitignore

## How to Run in VS Code

1. Open VS Code.
2. Open the project folder named `StudentGradeTracker`.
3. Make sure Java is installed and configured in VS Code.
4. Open a terminal in the project root.
5. Compile the project using:

   javac src/*.java -d out

6. Run the application using:

   java -cp out Main

7. The menu will appear in the console and you can start using the app.

## Example Output

===== STUDENT GRADE TRACKER =====
1. Add Student
2. Display All Students
3. Search Student
4. Update Student
5. Delete Student
6. Class Statistics
7. Display Topper
8. Save Data
9. Exit

Enter your choice: 1
Enter Student ID: S101
Enter Student Name: Alice Johnson
Enter Department: Computer Science
Enter mark for Math (0-100): 90
Enter mark for Science (0-100): 85
Enter mark for English (0-100): 88
Enter mark for History (0-100): 78
Enter mark for Computer (0-100): 92
Student added successfully.

=== STUDENT RECORDS ===
Student ID    Name                 Department      Total      Average    Grade
--------------------------------------------------------------------------
S101          Alice Johnson        Computer Science  433.00     86.60      A

## Future Improvements

- Add student sorting by name or grade
- Add a GUI version using JavaFX or Swing
- Add password protection for admin features
- Include more detailed performance analysis
- Add search filters by department and grade

## Notes

This project is designed to be clean, readable, and suitable for internship submission and GitHub portfolio work.
