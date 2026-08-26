import java.util.Arrays;

public class Student {
    private String studentId;
    private String name;
    private String department;
    private double[] marks;

    public static final String[] SUBJECTS = {
        "Math",
        "Science",
        "English",
        "History",
        "Computer"
    };

    public Student(String studentId, String name, String department, double[] marks) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        if (marks == null || marks.length != SUBJECTS.length) {
            throw new IllegalArgumentException("Student must have marks for all 5 subjects.");
        }

        this.studentId = studentId.trim();
        this.name = name.trim();
        this.department = department.trim();
        this.marks = new double[SUBJECTS.length];

        for (int i = 0; i < marks.length; i++) {
            setMark(i, marks[i]);
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.studentId = studentId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        this.department = department.trim();
    }

    public double[] getMarks() {
        return Arrays.copyOf(marks, marks.length);
    }

    public void setMarks(double[] newMarks) {
        if (newMarks == null || newMarks.length != SUBJECTS.length) {
            throw new IllegalArgumentException("Student must have marks for all 5 subjects.");
        }
        for (int i = 0; i < newMarks.length; i++) {
            setMark(i, newMarks[i]);
        }
    }

    public void setMark(int index, double mark) {
        if (index < 0 || index >= marks.length) {
            throw new IndexOutOfBoundsException("Invalid subject index.");
        }
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks[index] = mark;
    }

    public double getMark(int index) {
        if (index < 0 || index >= marks.length) {
            throw new IndexOutOfBoundsException("Invalid subject index.");
        }
        return marks[index];
    }

    public double calculateTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / marks.length;
    }

    public double calculatePercentage() {
        return (calculateTotal() / (marks.length * 100)) * 100;
    }

    public String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public boolean isPassed() {
        return !calculateGrade().equals("F");
    }

    @Override
    public String toString() {
        return "Student{" +
            "studentId='" + studentId + '\'' +
            ", name='" + name + '\'' +
            ", department='" + department + '\'' +
            ", marks=" + Arrays.toString(marks) +
            '}';
    }
}
