import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentDAO {

    public static void addStudent(Student student) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO students (id, name, email, marks) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, student.id);
            ps.setString(2, student.name);
            ps.setString(3, student.email);
            ps.setDouble(4, student.marks);

            ps.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                double marks = rs.getDouble("marks");

                System.out.println(
                        id + " | " +
                        name + " | " +
                        email + " | " +
                        marks
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public static void searchStudent(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM students WHERE id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Student Found!");

                System.out.println(
                        "ID: " + rs.getInt("id"));

                System.out.println(
                        "Name: " + rs.getString("name"));

                System.out.println(
                        "Email: " + rs.getString("email"));

                System.out.println(
                        "Marks: " + rs.getDouble("marks"));

            } else {

                System.out.println("Student not found!");

            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
    public static void updateStudent(int id, String name, String email, double marks) {

    try {
        Connection con = DBConnection.getConnection();

        String query =
                "UPDATE students SET name = ?, email = ?, marks = ? WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setDouble(3, marks);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public static void deleteStudent(int id) {

    try {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM students WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}