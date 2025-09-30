package CEA_ColV.Application.UsesCases;

import CEA_ColV.Domain.Entities.Usuario;
import CEA_ColV.Domain.repositories.UsuarioRepository;

public class CrearUsuario {
        private UsuarioRepository repo;

        public CrearUsuario(UsuarioRepository repo) {
            this.repo = repo;
        }

        public boolean ejecutar(Usuario usuario) {
            return repo.crear(usuario);
        }
}