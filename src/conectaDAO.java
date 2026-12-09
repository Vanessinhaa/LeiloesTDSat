import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {
        Connection conn = null;

        try {

String url = "jdbc:mysql://localhost/uc11?useSSL=false&allowPublicKeyRetrieval=true";
            String usuario = "root";
            String senha = System.getenv("DB_PASSWORD");

            if (senha == null || senha.isBlank()) {
                throw new SQLException("Variável DB_PASSWORD não configurada.");
            }

            conn = DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                    "Erro ConectaDAO: " + erro.getMessage());
        }

        return conn;
    }
}
