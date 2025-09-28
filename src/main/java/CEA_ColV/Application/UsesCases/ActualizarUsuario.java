package CEA_ColV.Application.UsesCases;

import CEA_ColV.Domain.Entities.Usuario;
import CEA_ColV.Domain.repositories.UsuarioRepository;

public class ActualizarUsuario {
    private UsuarioRepository repo;

    public ActualizarUsuario(UsuarioRepository repo) {
        this.repo = repo;
    }

    public boolean ejecutar(Usuario usuario) {
        return repo.actualizar(usuario);
    }
}
