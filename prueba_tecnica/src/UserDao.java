import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

        public void crear(User user) {

            if (user.getNombre() == null || user.getNombre().isEmpty()) {
                System.out.println("400 Bad Request - El nombre es obligatorio");
                return;
            }

            if (!user.getEmail().contains("@")) {
                System.out.println("400 Bad Request - Email inválido");
                return;
            }

            String sql = "INSERT INTO users(nombre, email) VALUES (?, ?)";

            try (Connection con = Conexion.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, user.getNombre());
                ps.setString(2, user.getEmail());
                ps.executeUpdate();

                System.out.println("201 Created - Usuario creado correctamente");

            } catch (Exception e) {

                System.out.println("500 Internal Server Error - " + e.getMessage());
            }
        }

        public List<User> listar() {

            List<User> lista = new ArrayList<>();
            String sql = "SELECT * FROM users";

            try (Connection con = Conexion.getConnection();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    lista.add(new User(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email")
                    ));
                }

                System.out.println("200 OK - Lista obtenida");

            } catch (Exception e) {
                System.out.println("500 Internal Server Error - " + e.getMessage());
            }

            return lista;
        }
        public void actualizar(User user) {


            if (user.getNombre() == null || user.getNombre().isEmpty()) {
                System.out.println("400 Bad Request - Nombre vacío");
                return;
            }

            String check = "SELECT * FROM users WHERE id=?";
            String sql = "UPDATE users SET nombre=?, email=? WHERE id=?";

            try (Connection con = Conexion.getConnection();
                 PreparedStatement psCheck = con.prepareStatement(check)) {

                // 🔵 VERIFICAR SI EXISTE (404)
                psCheck.setInt(1, user.getId());
                ResultSet rs = psCheck.executeQuery();

                if (!rs.next()) {
                    System.out.println("404 Not Found - Usuario no existe");
                    return;
                }
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, user.getNombre());
                ps.setString(2, user.getEmail());
                ps.setInt(3, user.getId());
                ps.executeUpdate();

                System.out.println("200 OK - Usuario actualizado");

            } catch (Exception e) {
                System.out.println("500 Internal Server Error - " + e.getMessage());
            }
        }


        public void eliminar(int id) {

            String check = "SELECT * FROM users WHERE id=?";
            String sql = "DELETE FROM users WHERE id=?";

            try (Connection con = Conexion.getConnection();
                 PreparedStatement psCheck = con.prepareStatement(check)) {

                psCheck.setInt(1, id);
                ResultSet rs = psCheck.executeQuery();

                if (!rs.next()) {
                    System.out.println("404 Not Found - Usuario no existe");
                    return;
                }

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();

                System.out.println("200 OK - Usuario eliminado");

            } catch (Exception e) {
                System.out.println("500 Internal Server Error - " + e.getMessage());
            }
        }
    }