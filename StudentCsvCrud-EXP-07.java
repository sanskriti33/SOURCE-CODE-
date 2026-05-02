import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

class StudentRecord {
    String studentId;
    String name;
    String branch;
    int marks1;
    int marks2;
    int marks3;
    int marks4;
    int marks5;
    double percentage;

    StudentRecord(String studentId, String name, String branch, int marks1, int marks2, int marks3,
                  int marks4, int marks5, double percentage) {
        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
        this.marks4 = marks4;
        this.marks5 = marks5;
        this.percentage = percentage;
    }

    String toCsvRow() {
        return String.format(
            Locale.US,
            "%s,%s,%s,%d,%d,%d,%d,%d,%.2f",
            studentId, name, branch, marks1, marks2, marks3, marks4, marks5, percentage
        );
    }

    @Override
    public String toString() {
        return String.format(
            Locale.US,
            "%-5s %-14s %-5s %3d %3d %3d %3d %3d %6.2f",
            studentId, name, branch, marks1, marks2, marks3, marks4, marks5, percentage
        );
    }
}

public class StudentCsvCrud {
    private static final Path CSV_PATH = Paths.get("Students.csv");
    private static final String HEADER =
        "studentId,name,branch,marks1,marks2,marks3,marks4,marks5,percentage";

    public static void main(String[] args) {
        System.out.println("ASSIGNMENT-7");
        System.out.println("STUDENT CSV CRUD OPERATIONS");

        createInitialCsv();
        displayFile("Initial Students.csv content");

        addThreeRows();
        displayFile("After adding 3 more rows");

        updateAllRowsWithCorrectMarks();
        displayFile("After updating marks and percentage");

        deleteRow("S004");
        displayFile("After deleting student S004");

        showExceptionCondition();
    }

    private static void createInitialCsv() {
        System.out.println("\nCREATE: Creating Students.csv with header and 2 initial rows.");
        try {
            List<StudentRecord> students = new ArrayList<>();
            students.add(new StudentRecord("S001", "Aarav Sharma", "CSE", 78, 82, 88, 0, 0, 0.00));
            students.add(new StudentRecord("S002", "Diya Patel", "IT", 69, 74, 81, 0, 0, 0.00));
            writeStudents(CSV_PATH, students);
            System.out.println("Students.csv created successfully.");
        } catch (IOException exception) {
            System.out.println("IOException while creating file: " + exception.getMessage());
        }
    }

    private static void addThreeRows() {
        System.out.println("\nCREATE: Adding 3 rows through Java program with marks4 and marks5 as zero.");
        try {
            List<StudentRecord> students = readStudents(CSV_PATH);
            students.add(new StudentRecord("S003", "Kabir Mehta", "ECE", 84, 79, 91, 0, 0, 0.00));
            students.add(new StudentRecord("S004", "Meera Nair", "CSE", 72, 88, 77, 0, 0, 0.00));
            students.add(new StudentRecord("S005", "Rohan Das", "ME", 66, 71, 73, 0, 0, 0.00));
            writeStudents(CSV_PATH, students);
            System.out.println("3 rows added successfully.");
        } catch (IOException exception) {
            System.out.println("IOException while adding rows: " + exception.getMessage());
        }
    }

    private static void updateAllRowsWithCorrectMarks() {
        System.out.println("\nUPDATE: Updating all rows with correct marks and percentage.");
        try {
            List<StudentRecord> students = readStudents(CSV_PATH);

            for (StudentRecord student : students) {
                switch (student.studentId) {
                    case "S001":
                        student.marks1 = 78;
                        student.marks2 = 82;
                        student.marks3 = 88;
                        student.marks4 = 91;
                        student.marks5 = 86;
                        break;
                    case "S002":
                        student.marks1 = 69;
                        student.marks2 = 74;
                        student.marks3 = 81;
                        student.marks4 = 79;
                        student.marks5 = 85;
                        break;
                    case "S003":
                        student.marks1 = 84;
                        student.marks2 = 79;
                        student.marks3 = 91;
                        student.marks4 = 87;
                        student.marks5 = 90;
                        break;
                    case "S004":
                        student.marks1 = 72;
                        student.marks2 = 88;
                        student.marks3 = 77;
                        student.marks4 = 81;
                        student.marks5 = 80;
                        break;
                    case "S005":
                        student.marks1 = 66;
                        student.marks2 = 71;
                        student.marks3 = 73;
                        student.marks4 = 75;
                        student.marks5 = 78;
                        break;
                    default:
                        break;
                }

                student.percentage = calculatePercentage(student);
            }

            writeStudents(CSV_PATH, students);
            System.out.println("All rows updated successfully.");
        } catch (IOException exception) {
            System.out.println("IOException while updating rows: " + exception.getMessage());
        }
    }

    private static double calculatePercentage(StudentRecord student) {
        int total = student.marks1 + student.marks2 + student.marks3 + student.marks4 + student.marks5;
        return (total / 500.0) * 100.0;
    }

    private static void deleteRow(String studentId) {
        System.out.println("\nDELETE: Removing row for studentId = " + studentId + ".");
        try {
            List<StudentRecord> students = readStudents(CSV_PATH);
            boolean removed = false;

            Iterator<StudentRecord> iterator = students.iterator();
            while (iterator.hasNext()) {
                StudentRecord student = iterator.next();
                if (student.studentId.equals(studentId)) {
                    iterator.remove();
                    removed = true;
                    break;
                }
            }

            writeStudents(CSV_PATH, students);
            if (removed) {
                System.out.println("Row deleted successfully.");
            } else {
                System.out.println("Student ID not found.");
            }
        } catch (IOException exception) {
            System.out.println("IOException while deleting row: " + exception.getMessage());
        }
    }

    private static void displayFile(String title) {
        System.out.println("\nREAD: " + title);
        try {
            List<StudentRecord> students = readStudents(CSV_PATH);
            System.out.println("ID    Name           Brnch M1  M2  M3  M4  M5   %");
            for (StudentRecord student : students) {
                System.out.println(student);
            }
        } catch (IOException exception) {
            System.out.println("IOException while reading file: " + exception.getMessage());
        }
    }

    private static List<StudentRecord> readStudents(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<StudentRecord> students = new ArrayList<>();

        for (int index = 1; index < lines.size(); index++) {
            String[] columns = lines.get(index).split(",");
            if (columns.length != 9) {
                continue;
            }

            students.add(new StudentRecord(
                columns[0],
                columns[1],
                columns[2],
                Integer.parseInt(columns[3]),
                Integer.parseInt(columns[4]),
                Integer.parseInt(columns[5]),
                Integer.parseInt(columns[6]),
                Integer.parseInt(columns[7]),
                Double.parseDouble(columns[8])
            ));
        }

        return students;
    }

    private static void writeStudents(Path path, List<StudentRecord> students) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (StudentRecord student : students) {
            lines.add(student.toCsvRow());
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    private static void showExceptionCondition() {
        System.out.println("\nEXCEPTION CONDITION:");
        System.out.println("Trying to read MissingStudents.csv to demonstrate IOException handling.");
        try {
            Files.readAllLines(Paths.get("MissingStudents.csv"), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            System.out.println("Caught IOException successfully: " + exception.getMessage());
        }
    }
}
