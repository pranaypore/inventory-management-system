import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class InventoryManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/inventory";
        String user = "root";       
        String password = "Pore@1316"; 

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            // Query inventory table
            ResultSet rs = stmt.executeQuery("SELECT * FROM inventory");

            System.out.println("ID\tItem\tQuantity\tPrice");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("item_name") + "\t" +
                    rs.getInt("quantity") + "\t\t" +
                    rs.getDouble("price")
                );
            }

            // Close connection
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
