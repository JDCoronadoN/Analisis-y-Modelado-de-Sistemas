import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        String url = "jdbc:sqlite:tramites.db"; // Nombre de la base de datos SQLite

        // Código SQL para crear la tabla
        final String sql = """
            CREATE TABLE IF NOT EXISTS tramites (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                tipo_tramite TEXT NOT NULL,
                numero_carnet TEXT NOT NULL,
                nombre_gestor TEXT,
                telefono_gestor TEXT,
                direccion_gestor TEXT,
                nombre_propietario TEXT NOT NULL,
                documentos_entregados TEXT
            );
            """;

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            // Ejecuta la sentencia SQL
            stmt.execute(sql);
            System.out.println("Tabla 'tramites' creada exitosamente.");
        } catch (Exception e) {
            System.out.println("Error al crear la tabla 'tramites': " + e.getMessage());
        }
    }
}
