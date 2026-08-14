import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATA_DIRECTORY = "data";
    private static final String DATA_FILE = "students.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        FileManager fileManager = new FileManager(DATA_DIRECTORY, DATA_FILE);
        GradeTracker gradeTracker = new GradeTracker();

        try {
            List<Student> loadedStudents = fileManager.loadStudents();
            for (Student student : loadedStudents) {
                gradeTracker.addStudent(student);
            }
            System.out.println("Loaded " + loadedStudents.size() + " student records.");
        } catch (IOException e) {
            System.out.println("Warning: Unable to load student data. Starting with empty records.");
        } catch (IllegalArgumentException e) {
            System.out.println("Warning: Some records were invalid and ignored.");
        }

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 9.");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(gradeTracker, fileManager);
                    break;
                case 2:
                    gradeTracker.displayAllStudents();
                    break;
                case 3:
                    searchStudent(gradeTracker);
                    break;
                case 4:
                    updateStudent(gradeTracker, fileManager);
                    break;
                case 5:
                    deleteStudent(gradeTracker, fileManager);
                    break;
                case 6:
                    gradeTracker.displayStatistics();
                    break;
                case 7:
                    gradeTracker.displayTopper();
                    break;
                case 8:
                    saveStudents(gradeTracker, fileManager);
                    break;
                case 9:
                    saveStudents(gradeTracker, fileManager);
                    System.out.println("Exiting Student Grade Tracker. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 9.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== STUDENT GRADE TRACKER =====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Class Statistics");
        System.out.println("7. Display Topper");
        System.out.println("8. Save Data");
        System.out.println("9. Exit");
    }

    private static void addStudent(GradeTracker gradeTracker, FileManager fileManager) {
        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();
            if (studentId == null || studentId.trim().isEmpty()) {
                System.out.println("Student ID cannot be empty.");
                return;
            }

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();
            if (name == null || name.trim().isEmpty()) {
                System.out.println("Student name cannot be empty.");
                return;
            }

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();
            if (department == null || department.trim().isEmpty()) {
                System.out.println("Department cannot be empty.");
                return;
            }

            double[] marks = new double[Student.SUBJECTS.length];
            for (int i = 0; i < Student.SUBJECTS.length; i++) {
                while (true) {
                    System.out.print("Enter mark for " + Student.SUBJECTS[i] + " (0-100): ");
                    String markInput = scanner.nextLine();
                    try {
                        double mark = Double.parseDouble(markInput);
                        if (mark < 0 || mark > 100) {
                            System.out.println("Marks must be between 0 and 100.");
                            continue;
                        }
                        marks[i] = mark;
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Please enter a valid mark.");
                    }
                }
            }

            Student student = new Student(studentId, name, department, marks);
            gradeTracker.addStudent(student);
            saveStudents(gradeTracker, fileManager);
            System.out.println("Student added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchStudent(GradeTracker gradeTracker) {
        System.out.println("Search by: ");
        System.out.println("1. Student ID");
        System.out.println("2. Student Name");
        System.out.print("Enter choice: ");

        String option = scanner.nextLine();
        try {
            int searchChoice = Integer.parseInt(option.trim());

            switch (searchChoice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String studentId = scanner.nextLine();
                    Student sById = gradeTracker.findStudentById(studentId);
                    if (sById == null) {
                        System.out.println("Student not found.");
                    } else {
                        printStudentDetails(sById);
                    }
                    break;
                case 2:
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    List<Student> students = gradeTracker.findStudentsByName(name);
                    if (students.isEmpty()) {
                        System.out.println("No matching students found.");
                    } else {
                        for (Student student : students) {
                            printStudentDetails(student);
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid search option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter 1 or 2.");
        }
    }

    private static void updateStudent(GradeTracker gradeTracker, FileManager fileManager) {
        if (gradeTracker.getStudentCount() == 0) {
            System.out.println("No students available to update.");
            return;
        }

        System.out.print("Enter Student ID to update: ");
        String studentId = scanner.nextLine();
        Student student = gradeTracker.findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current details: ");
        printStudentDetails(student);

        System.out.println("Enter new values (leave blank to keep existing):");

        System.out.print("New Name: ");
        String newName = scanner.nextLine();

        System.out.print("New Department: ");
        String newDepartment = scanner.nextLine();

        double[] newMarks = null;
        System.out.print("Update subject marks? (y/n): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("y")) {
            newMarks = new double[Student.SUBJECTS.length];
            for (int i = 0; i < Student.SUBJECTS.length; i++) {
                while (true) {
                    System.out.print("Enter new mark for " + Student.SUBJECTS[i] + " (0-100): ");
                    String markInput = scanner.nextLine();
                    try {
                        double mark = Double.parseDouble(markInput);
                        if (mark < 0 || mark > 100) {
                            System.out.println("Marks must be between 0 and 100.");
                            continue;
                        }
                        newMarks[i] = mark;
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Please enter a valid mark.");
                    }
                }
            }
        }

        boolean updated = gradeTracker.updateStudent(studentId, newName, newDepartment, newMarks);
        if (updated) {
            saveStudents(gradeTracker, fileManager);
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private static void deleteStudent(GradeTracker gradeTracker, FileManager fileManager) {
        if (gradeTracker.getStudentCount() == 0) {
            System.out.println("No students available to delete.");
            return;
        }

        System.out.print("Enter Student ID to delete: ");
        String studentId = scanner.nextLine();

        boolean deleted = gradeTracker.removeStudentById(studentId);
        if (deleted) {
            saveStudents(gradeTracker, fileManager);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void saveStudents(GradeTracker gradeTracker, FileManager fileManager) {
        try {
            fileManager.saveStudents(gradeTracker.getAllStudents());
            System.out.println("Data saved successfully to " + fileManager.getDataFilePath());
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void printStudentDetails(Student student) {
        System.out.println("\nStudent ID: " + student.getStudentId());
        System.out.println("Name      : " + student.getName());
        System.out.println("Department: " + student.getDepartment());
        for (int i = 0; i < Student.SUBJECTS.length; i++) {
            System.out.println(Student.SUBJECTS[i] + " : " + student.getMarks()[i]);
        }
        System.out.println("Total     : " + student.calculateTotal());
        System.out.println("Average   : " + String.format("%.2f", student.calculateAverage()));
        System.out.println("Percentage: " + String.format("%.2f", student.calculatePercentage()) + "%");
        System.out.println("Grade     : " + student.calculateGrade());
    }
}
