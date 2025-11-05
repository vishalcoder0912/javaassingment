import java.sql.*;

public class JDBCInsert {
    public static void main(String[] args) {
        // Mandatory variable using your name
        String Jatin_data = "MySQL JDBC Insert by Jatin";

        // JDBC connection details
        String url = "jdbc:mysql://localhost:3306/college"; // database name: college
        String user = "root"; // MySQL username
        String password = ""; // leave blank if no password

        try {
            // 1. Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(Jatin_data);
            System.out.println("Driver Loaded Successfully!");

            // 2. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Successful!");

            // 3. Prepare SQL INSERT query
            String sql = "INSERT INTO students (name, roll_number) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            // 4. Set hardcoded values
            ps.setString(1, "Vishal");
            ps.setInt(2, 103);

            // 5. Execute update
            int rows = ps.executeUpdate();

            // 6. Confirmation message
            if (rows > 0) {
                System.out.println("Record Inserted Successfully!");
            } else {
                System.out.println("Insertion Failed.");
            }

            // 7. Close connection
            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found: " + e);
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e);
        }
    }
}
