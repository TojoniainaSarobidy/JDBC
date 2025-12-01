import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/java";
        String user = "postgres";
        String password = "tojoniaina";

        try {
            Connection co = DriverManager.getConnection(url, user, password);
            Statement stm = co.createStatement();
            ResultSet rs = stm.executeQuery("SELECT * FROM produit");

            while (rs.next()) {
                String name = rs.getString("Nom");
                double price = rs.getDouble("prix");
                System.out.println(name + ", vendu au prix de " + price + " euros.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}