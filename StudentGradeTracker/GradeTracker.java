import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GradeTracker {
    private final ArrayList<Student> students;

    public GradeTracker() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (findStudentById(student.getStudentId()) != null) {
            throw new IllegalArgumentException("Student ID already exists.");
        }
        students.add(student);
    }

    public boolean removeStudentById(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    public Student findStudentById(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return null;
        }

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }
        return null;
    }

    public List<Student> findStudentsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        List<Student> matches = new ArrayList<>();
        String searchName = name.trim().toLowerCase();

        for (Student student : students) {
            if (student.getName().toLowerCase().contains(searchName)) {
                matches.add(student);
            }
        }
        return matches;
    }

    public boolean updateStudent(String studentId, String newName, String newDepartment, double[] newMarks) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }

        if (newName != null && !newName.trim().isEmpty()) {
            student.setName(newName);
        }

        if (newDepartment != null && !newDepartment.trim().isEmpty()) {
            student.setDepartment(newDepartment);
        }

        if (newMarks != null) {
            student.setMarks(newMarks);
        }

        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public int getStudentCount() {
        return students.size();
    }

    public Student getTopper() {
        if (students.isEmpty()) {
            return null;
        }

        return students.stream()
            .max(Comparator.comparingDouble(Student::calculateTotal))
            .orElse(null);
    }

    public Student getHighestScorer() {
        return getTopper();
    }

    public Student getLowestScorer() {
        if (students.isEmpty()) {
            return null;
        }

        return students.stream()
            .min(Comparator.comparingDouble(Student::calculateTotal))
            .orElse(null);
    }

    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;
        for (Student student : students) {
            total += student.calculateAverage();
        }
        return total / students.size();
    }

    public int getPassedCount() {
        int count = 0;
        for (Student student : students) {
            if (student.isPassed()) {
                count++;
            }
        }
        return count;
    }

    public int getFailedCount() {
        return students.size() - getPassedCount();
    }

    public double getHighestTotal() {
        Student topper = getTopper();
        return topper == null ? 0 : topper.calculateTotal();
    }

    public double getLowestTotal() {
        Student lowest = getLowestScorer();
        return lowest == null ? 0 : lowest.calculateTotal();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n=== STUDENT RECORDS ===");
        System.out.printf("%-12s %-20s %-12s %-10s %-10s %-7s%n",
            "Student ID", "Name", "Department", "Total", "Average", "Grade");
        System.out.println("--------------------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-12s %-20s %-12s %-10.2f %-10.2f %-7s%n",
                student.getStudentId(),
                student.getName(),
                student.getDepartment(),
                student.calculateTotal(),
                student.calculateAverage(),
                student.calculateGrade());
        }
    }

    public void displayStatistics() {
        if (students.isEmpty()) {
            System.out.println("No student records available for statistics.");
            return;
        }

        Student topper = getTopper();
        Student lowest = getLowestScorer();

        System.out.println("\n=== CLASS STATISTICS ===");
        System.out.println("Total Students      : " + students.size());
        System.out.println("Class Average       : " + String.format("%.2f", getClassAverage()));
        System.out.println("Highest Scorer      : " + (topper != null ? topper.getName() + " (" + topper.calculateTotal() + ")" : "N/A"));
        System.out.println("Lowest Scorer       : " + (lowest != null ? lowest.getName() + " (" + lowest.calculateTotal() + ")" : "N/A"));
        System.out.println("Passed Students     : " + getPassedCount());
        System.out.println("Failed Students     : " + getFailedCount());
    }

    public void displayTopper() {
        Student topper = getTopper();
        if (topper == null) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n=== TOPPER ===");
        System.out.println("Student ID: " + topper.getStudentId());
        System.out.println("Name      : " + topper.getName());
        System.out.println("Department: " + topper.getDepartment());
        System.out.println("Total     : " + topper.calculateTotal());
        System.out.println("Average   : " + String.format("%.2f", topper.calculateAverage()));
        System.out.println("Grade     : " + topper.calculateGrade());
    }
}
