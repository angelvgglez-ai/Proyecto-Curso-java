package dao;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import model.Usuario;

public interface UsuarioDao {
    List<Usuario> listar();
    Optional<Usuario> buscar( UUID id );
    void guardar( Usuario usuario );
    boolean eliminar( UUID id );
}