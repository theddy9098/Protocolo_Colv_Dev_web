package CEA_ColV.Infrastructure.Persistente;

import CEA_ColV.Domain.Entities.Usuario;
import CEA_ColV.Domain.repositories.UsuarioRepository;
import CEA_ColV.Infrastructure.ConfigBD.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioRepositoryImp implements UsuarioRepository {
    private Connection connection;

    public UsuarioRepositoryImp(Connection connection) {
        this.connection = connection;
    }


    @Override
    public boolean crear(Usuario usuario) {
        try {
            String sql = "INSERT INTO usuarios (clave, nombre, rol) VALUES (?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, usuario.getClave());
            stmt.setString(2, usuario.getNombre());
            stmt.setString(3, usuario.getRol());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(Usuario usuario) {
    String sql = "UPDATE usuarios SET clave = ?, nombre = ?, rol = ? WHERE id = ?";
    try (Connection cn = ConexionBD.getConnection();
         PreparedStatement stmt = cn.prepareStatement(sql)) {

        stmt.setString(1, usuario.getClave());
        stmt.setString(2, usuario.getNombre());
        stmt.setString(3, usuario.getRol());
        stmt.setInt(4, usuario.getId());

        int rows = stmt.executeUpdate();
        return rows > 0; // true si se actualizó algún registro
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    @Override
    public Usuario buscarPorId(int id) {
        try {
            String sql = "SELECT * FROM usuarios WHERE id=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("clave"),
                        rs.getString("nombre"),
                        rs.getString("rol")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminar(Usuario usuario) {
        try {
            String sql = "DELETE FROM usuarios WHERE id=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, usuario.getId());
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
