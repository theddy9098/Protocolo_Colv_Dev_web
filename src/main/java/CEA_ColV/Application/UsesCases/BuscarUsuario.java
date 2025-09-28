package CEA_ColV.Application.UsesCases;

import CEA_ColV.Domain.Entities.Usuario;
import CEA_ColV.Domain.repositories.UsuarioRepository;

public class BuscarUsuario {
    private UsuarioRepository repo;

    public BuscarUsuario(UsuarioRepository repo) {
        this.repo = repo;
    }

    public Usuario ejecutar(int id) {
        return repo.buscarPorId(id);
    }
}
