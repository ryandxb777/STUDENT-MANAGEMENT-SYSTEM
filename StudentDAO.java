import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public static void addStudent(String name, String rollNo, int age) {
        String sql = "INSERT INTO students (name, roll_no, age) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return;

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, name);
                statement.setString(2, rollNo);
                statement.setInt(3, age);
                statement.executeUpdate();
                System.out.println("Student Added Successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    public static void viewStudents() {
        String sql = "SELECT * FROM students";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return;

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                boolean found = false;

                while (result.next()) {
                    found = true;
                    System.out.println("ID: " + result.getInt("id"));
                    System.out.println("Name: " + result.getString("name"));
                    System.out.println("Roll No: " + result.getString("roll_no"));
                    System.out.println("Age: " + result.getInt("age"));
                    System.out.println("----------------------");
                }

                if (!found) {
                    System.out.println("No students available.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error viewing students: " + e.getMessage());
        }
    }
    public static String searchStudent(String rollNo) {
        String sql = "SELECT * FROM students WHERE roll_no = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return "Database connection failed!";

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, rollNo);

                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        return "Student Found!\n\n"
                                + "Name: " + result.getString("name") + "\n"
                                + "Roll No: " + result.getString("roll_no") + "\n"
                                + "Age: " + result.getInt("age");
                    }
                    return "Student Not Found!";
                }
            }
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }


    public static String updateStudent(String rollNo, String name, int age) {
        String sql = "UPDATE students SET name = ?, age = ? WHERE roll_no = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return "Database connection failed!";

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, name);
                statement.setInt(2, age);
                statement.setString(3, rollNo);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    return "Student Updated Successfully!";
                } else {
                    return "Student Not Found!";
                }
            }
        } catch (SQLException e) {
            return "Error: " + e.getMessage();
        }
    }

    public static void deleteStudent(String rollNo) {
        String sql = "DELETE FROM students WHERE roll_no = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return;

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, rollNo);

                int rows = statement.executeUpdate();
                System.out.println(rows > 0 ? "Student Deleted Successfully!" : "Student Not Found!");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
    public static java.util.List<String> getAllStudents() {

        java.util.List<String> students = new java.util.ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return students;

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 var result = statement.executeQuery()) {

                while (result.next()) {
                    students.add(
                            "ID: " + result.getInt("id") +
                                    "\nName: " + result.getString("name") +
                                    "\nRoll No: " + result.getString("roll_no") +
                                    "\nAge: " + result.getInt("age")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
    }