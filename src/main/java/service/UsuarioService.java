package service;

import dao.UsuarioDao;
import dto.UsuarioDatos;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import model.Usuario;

public class UsuarioService {
    private final UsuarioDao dao;

    public UsuarioService( UsuarioDao dao ) {
        this.dao = dao;
    }

    public Usuario crear( UsuarioDatos datos ) {
        Usuario usuario = convertir( UUID.randomUUID(), datos );
        dao.guardar( usuario );
        return usuario;
    }

    public List<Usuario> listar() {
        return dao.listar();
    }

    public Optional<Usuario> buscar( UUID id ) {
        return dao.buscar( id );
    }

    public Optional<Usuario> editar( UUID id, UsuarioDatos datos ) {
        if ( dao.buscar( id ).isEmpty() ) {
            return Optional.empty();
        }
        Usuario usuario = convertir( id, datos );
        dao.guardar( usuario );
        
        return Optional.of( usuario );
    }

    public boolean eliminar( UUID id ) {
        return dao.eliminar( id );
    }

    private Usuario convertir( UUID id, UsuarioDatos datos ) {
        return new Usuario( id, datos.nombre(), datos.apellidos(), datos.telefono(), datos.correo(), datos.edad() );
    }
}