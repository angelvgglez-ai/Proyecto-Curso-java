package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import model.Usuario;

public class UsuarioMemoriaDao implements UsuarioDao {
    private static final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public List<Usuario> listar() {
        return List.copyOf( usuarios );
    }

    @Override
    public Optional<Usuario> buscar( UUID id ) {
        return usuarios.stream().filter( usuario -> usuario.id().equals( id ) ).findFirst();
    }

    @Override
    public void guardar( Usuario usuario ) {
        for ( int i = 0; i < usuarios.size(); i++ ) {
            if ( usuarios.get( i ).id().equals( usuario.id() ) ) {
                usuarios.set( i, usuario );
                return;
            }
        }
        
        usuarios.add( usuario );
    }

    @Override
    public boolean eliminar( UUID id ) {
        return usuarios.removeIf( usuario -> usuario.id().equals( id ) );
    }
}