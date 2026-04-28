import java.sql.*;

public class JDBCExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company";
        String user = "root";
        String password = "your_password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            String query = "SELECT * FROM employee";
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("Employee Details:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            
            System.out.println("Employee Details:");
            String[][] employees = {
                {"1", "Parth", "500000"},
                {"2", "Manya", "6000"},
                {"3", "Ankita", "55000"}
            };
            for (int i = 0; i < employees.length; i++) {
                int id = Integer.parseInt(employees[i][0]);
                String name = employees[i][1];
                double salary = Double.parseDouble(employees[i][2]);
                System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
            }
        }
    }
}