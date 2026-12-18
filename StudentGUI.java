import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
public class StudentGUI extends JFrame {

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(JLabel.CENTER);

        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField rollField = new JTextField();
            JTextField ageField = new JTextField();

            Object[] fields = {
                    "Student Name:", nameField,
                    "Roll Number:", rollField,
                    "Age:", ageField
            };

            int result = JOptionPane.showConfirmDialog(
                    this, fields, "Add Student", JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                try {
                    StudentDAO.addStudent(
                            nameField.getText(),
                            rollField.getText(),
                            Integer.parseInt(ageField.getText())
                    );
                    JOptionPane.showMessageDialog(this, "Student added!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Enter a valid age.");
                }
            }
        });
        JButton viewButton = new JButton("View Students");viewButton.addActionListener(e -> {
            try {
                StringBuilder records = new StringBuilder();
                for (String student : StudentDAO.getAllStudents()) {
                    records.append(student).append("\n\n");
                }

                JTextArea area = new JTextArea(records.toString(), 15, 30);
                area.setEditable(false);

                JOptionPane.showMessageDialog(
                        this, new JScrollPane(area), "Student Records",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JButton searchButton = new JButton("Search Student");
        searchButton.addActionListener(e -> {
            String rollNo = JOptionPane.showInputDialog(
                    this, "Enter Roll Number:"
            );

            if (rollNo != null && !rollNo.trim().isEmpty()) {
                String result = StudentDAO.searchStudent(rollNo.trim());
                JOptionPane.showMessageDialog(this, result, "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        updateButton.addActionListener(e -> {
            String rollNo = JOptionPane.showInputDialog(this, "Enter Roll Number:");
            if (rollNo == null || rollNo.trim().isEmpty()) return;

            String name = JOptionPane.showInputDialog(this, "Enter New Name:");
            if (name == null || name.trim().isEmpty()) return;

            String ageText = JOptionPane.showInputDialog(this, "Enter New Age:");
            if (ageText == null) return;

            try {
                int age = Integer.parseInt(ageText);
                StudentDAO.updateStudent(rollNo.trim(), name.trim(), age);
                JOptionPane.showMessageDialog(this, "Update request completed!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid age.");
            }

        });
        deleteButton.addActionListener(e -> {
            String rollNo = JOptionPane.showInputDialog(
                    this, "Enter Roll Number to Delete:"
            );

            if (rollNo == null || rollNo.trim().isEmpty()) return;

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                StudentDAO.deleteStudent(rollNo.trim());
                JOptionPane.showMessageDialog(this, "Delete request completed!");
            }
        });
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

        panel.add(addButton);
        panel.add(viewButton);
        panel.add(searchButton);
        panel.add(updateButton);
        panel.add(deleteButton);

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGUI().setVisible(true);
        });
    }

}

