import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    public static Connection connect() {
        try {
            return DriverManager.getConnection("jdbc:sqlite:students.db");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, "
                + "roll_no TEXT UNIQUE NOT NULL, "
                + "age INTEGER NOT NULL)";

        try (Connection connection = connect()) {
            if (connection == null) return;

            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
                System.out.println("Student Table Created!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}