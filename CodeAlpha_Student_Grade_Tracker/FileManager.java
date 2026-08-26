import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final Path dataDirectory;
    private final Path dataFile;

    public FileManager(String directoryPath, String fileName) {
        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            throw new IllegalArgumentException("Directory path cannot be empty.");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty.");
        }

        this.dataDirectory = Paths.get(directoryPath);
        this.dataFile = this.dataDirectory.resolve(fileName);
    }

    public void ensureDataDirectoryExists() throws IOException {
        Files.createDirectories(dataDirectory);
    }

    public void saveStudents(List<Student> students) throws IOException {
        ensureDataDirectoryExists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile.toFile()))) {
            for (Student student : students) {
                writer.write(formatStudent(student));
                writer.newLine();
            }
        }
    }

    public List<Student> loadStudents() throws IOException {
        List<Student> students = new ArrayList<>();

        if (!Files.exists(dataFile)) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                Student student = parseStudent(line);
                if (student != null) {
                    students.add(student);
                }
            }
        }

        return students;
    }

    private String formatStudent(Student student) {
        StringBuilder builder = new StringBuilder();
        builder.append(student.getStudentId()).append(",")
            .append(student.getName()).append(",")
            .append(student.getDepartment()).append(",");

        double[] marks = student.getMarks();
        for (int i = 0; i < marks.length; i++) {
            builder.append(marks[i]);
            if (i < marks.length - 1) {
                builder.append(",");
            }
        }

        return builder.toString();
    }

    private Student parseStudent(String line) {
        String[] parts = line.split(",");
        if (parts.length != 8) {
            return null;
        }

        try {
            String studentId = parts[0].trim();
            String name = parts[1].trim();
            String department = parts[2].trim();
            double[] marks = new double[5];

            for (int i = 0; i < 5; i++) {
                marks[i] = Double.parseDouble(parts[i + 3].trim());
            }

            return new Student(studentId, name, department, marks);
        } catch (Exception e) {
            System.out.println("Skipping invalid record: " + line);
            return null;
        }
    }

    public boolean fileExists() {
        return Files.exists(dataFile);
    }

    public String getDataFilePath() {
        return dataFile.toString();
    }
}
