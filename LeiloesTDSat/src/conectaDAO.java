import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/uc11?useSSL=false&serverTimezone=UTC",
                "root",
                "W7nd9ws"   // coloque a senha se existir
            );

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver MySQL não encontrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO: " + e.getMessage());
        }

        return conn;
    }
}
