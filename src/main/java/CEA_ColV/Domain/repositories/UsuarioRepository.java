package CEA_ColV.Domain.repositories;

import CEA_ColV.Domain.Entities.Usuario;

public interface UsuarioRepository {
    boolean crear(Usuario usuario);
    boolean actualizar(Usuario usuario);
    Usuario buscarPorId(int id);
    boolean eliminar(Usuario usuario);
}
