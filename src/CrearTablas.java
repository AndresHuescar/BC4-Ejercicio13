import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class CrearTablas {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "RIBERA";
        String password = "ribera";

        String sqlEmpresa = "CREATE TABLE EMPRESA (" +
                "ID NUMBER PRIMARY KEY, " +
                "NOMBRE VARCHAR2(50))";

        String sqlTrabajador = "CREATE TABLE TRABAJADOR (" +
                "ID NUMBER PRIMARY KEY, " +
                "NOMBRE VARCHAR2(50), " +
                "SALARIO NUMBER, " +
                "EMPRESA_ID NUMBER, " +
                "FOREIGN KEY (EMPRESA_ID) REFERENCES EMPRESA(ID))";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement st = conn.createStatement()) {

            st.executeUpdate(sqlEmpresa);
            st.executeUpdate(sqlTrabajador);

            System.out.println("tablas se han creado bien");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}