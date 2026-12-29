
import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    private static final String url=
            "jdbc:mysql://localhost:3306/StudentManagementDB";

    private static final String user="root";
    private static final String password=
            System.getenv("DB_PASSWORD");

    public static void main(String[] args) {
        try(
                Connection con=DriverManager.getConnection(url,user,password);
                Scanner sc=new Scanner(System.in);
        ){

            System.out.println("database connected successfully");

            int choice;
            do {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");

                while (true) {
                    String input = sc.nextLine();

                    try {
                        choice = Integer.parseInt(input);

                        if (choice >= 1 && choice <= 6) {
                            break;
                        }

                        System.out.println("Please enter a choice between 1 and 6.");

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                    }

                    System.out.print("Enter your choice again: ");
                }

                switch (choice) {

                    case 1:
                        addStudent(con, sc);
                        break;

                    case 2:
                        displayStudents(con);
                        break;

                    case 3:
                        searchStudent(con, sc);
                        break;

                    case 4:
                        updateStudent(con, sc);
                        break;

                    case 5:
                        deleteStudent(con, sc);
                        break;

                    case 6:
                        System.out.println("Exiting application...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 6);


        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }

//   ADD STUDENTS
    public static void addStudent(Connection con,Scanner sc) throws SQLException{

        String name;

        while (true) {
            System.out.print("Enter student name: ");
            name = sc.nextLine();

            if (!name.trim().isEmpty()) {
                break;
            }

            System.out.println("Name cannot be empty. Please try again.");
        }

        int age;

        while (true) {
            System.out.print("Enter student age: ");
            String input = sc.nextLine();

            try {
                age = Integer.parseInt(input);

                if (age >= 1 && age <= 120) {
                    break;
                }

                System.out.println("Age must be between 1 and 120.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        String email;

        while (true) {
            System.out.print("Enter student email: ");
            email = sc.nextLine();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            }

            System.out.println("Please enter a valid email.");
        }

        String course;

        while (true) {
            System.out.print("Enter student course: ");
            course = sc.nextLine();

            if (!course.trim().isEmpty()) {
                break;
            }

            System.out.println("Course cannot be empty. Please try again.");
        }

        String query="insert into students(name,age,email,course) values(?,?,?,?)";
        try(PreparedStatement ps=con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, email);
            ps.setString(4, course);

            int rows=ps.executeUpdate();
            if(rows>0) {
                System.out.println("Student added successfully");
            }
        }
        catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This email is already registered! Please try again.");
        }
    }
//    DISPLAY STUDENTS
    public static void displayStudents(Connection con) throws SQLException
    {
        String query= "select * from students";

        try(Statement st=con.createStatement();

        ResultSet rs=st.executeQuery(query)) {

            System.out.println("\n==== Student Records ====");
            boolean found = false;

            while (rs.next()) {
                found= true;

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String email = rs.getString("email");
                String course = rs.getString("course");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Age: " + age);
                System.out.println("Email: " + email);
                System.out.println("Course: " + course);

                System.out.println("--------------------------");
            }
            if(!found){
                System.out.println("No student records found!");
            }
        }
    }

//    SEARCH STUDENT
    public static void searchStudent(Connection con,Scanner sc) throws SQLException{
        int id;

        while (true) {
            System.out.print("Enter student ID: ");
            String input = sc.nextLine();

            try {
                id = Integer.parseInt(input);

                if (id > 0) {
                    break;
                }

                System.out.println("Student ID must be greater than 0.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid student ID.");
            }
        }

        String query="select * from students where id= ?";

        try(PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n===== STUDENT FOUND =====");

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Course: " + rs.getString("course"));
                } else {
                    System.out.println("Student not found!");
                }
            }
        }
    }

    public static void updateStudent(Connection con,Scanner sc) throws SQLException {
        int id;

        while (true) {
            System.out.print("Enter student ID: ");
            String input = sc.nextLine();

            try {
                id = Integer.parseInt(input);

                if (id > 0) {
                    break;
                }

                System.out.println("Student ID must be greater than 0.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid student ID.");
            }
        }

        // Validate Name
        String name;

        while (true) {
            System.out.print("Enter new name: ");
            name = sc.nextLine();

            if (!name.trim().isEmpty()) {
                break;
            }

            System.out.println("Name cannot be empty. Please try again.");
        }

        // Validate Age
        int age;

        while (true) {
            System.out.print("Enter new age: ");
            String input = sc.nextLine();

            try {
                age = Integer.parseInt(input);

                if (age >= 1 && age <= 120) {
                    break;
                }

                System.out.println("Age must be between 1 and 120.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        // Validate Email
        String email;

        while (true) {
            System.out.print("Enter new email: ");
            email = sc.nextLine();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            }

            System.out.println("Please enter a valid email.");
        }

        // Validate Course
        String course;

        while (true) {
            System.out.print("Enter new course: ");
            course = sc.nextLine();

            if (!course.trim().isEmpty()) {
                break;
            }

            System.out.println("Course cannot be empty. Please try again.");
        }

        String query =
                "UPDATE Students SET name = ?, age = ?, email = ?, course = ? WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, email);
            ps.setString(4, course);
            ps.setInt(5, id);


            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }
        catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This email is already registered with another student! Try again.");
        }
    }


//  DELETE STUDENT
    public static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        int id;

        while (true) {
            System.out.print("Enter student ID: ");
            String input = sc.nextLine();

            try {
                id = Integer.parseInt(input);

                if (id > 0) {
                    break;
                }

                System.out.println("Student ID must be greater than 0.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid student ID.");
            }
        }
        String query="DELETE FROM Students WHERE id = ?";

        try(PreparedStatement ps=con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }
    }
}
