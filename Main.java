import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        DatabaseConnection.createTable();

        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Student Name: ");
                    String name = input.nextLine();

                    System.out.print("Roll Number: ");
                    String rollNo = input.nextLine();

                    System.out.print("Age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    StudentDAO.addStudent(name, rollNo, age);
                    break;

                case 2:
                    System.out.println("\nSTUDENT RECORDS");
                    StudentDAO.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    String searchRoll = input.nextLine();

                    StudentDAO.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Update: ");
                    String updateRoll = input.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = input.nextInt();
                    input.nextLine();

                    StudentDAO.updateStudent(updateRoll, newName, newAge);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Delete: ");
                    String deleteRoll = input.nextLine();

                    StudentDAO.deleteStudent(deleteRoll);
                    break;

                case 6:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        input.close();
    }
}