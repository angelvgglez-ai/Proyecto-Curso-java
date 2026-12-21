package controller;

import dao.UsuarioMemoriaDao;
import dto.UsuarioDatos;
import model.Usuario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import service.UsuarioService;
import util.Actions;
import util.UsuariosEjemplo;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.UUID;

/**
 * @author Jesus V. G. on 20-12-2026
 */
public class CrudUsuarios {
    private static final Logger logger = LogManager.getLogger( CrudUsuarios.class );
    
    private static final UsuarioService service = new UsuarioService( new UsuarioMemoriaDao() );
    
    private final Scanner scanner;
    
    static {
        UsuariosEjemplo.cargar( service );
    }
    
    public CrudUsuarios() {
        this.scanner = new Scanner( System.in );
    }
    
    public void run() {
        logger.info( "Ejecutando CrudUsuarios" );
        
        try {
            init();
        } catch ( NoSuchElementException e ) {
            System.out.println( "\nEntrada finalizada. Hasta luego." );
        }
    }
    
    public void init() {
        while ( true ) {
            System.out.println( "\n--- Menú de usuarios ---" );
            
            for ( Actions action : Actions.values() ) {
                System.out.printf( "%d. %s%n", action.getOption(), action.getDescription() );
            }
            
            String opcion = leer( "Opción: " );
            
            try {
                Actions action = Actions.fromOption( Integer.parseInt( opcion ) ).orElse( null );
                
                if ( action == null ) {
                    System.out.println( "Opción inválida." );
                    
                    continue;
                }
                
                switch ( action ) {
                    case CREATE -> crear();
                    case LIST -> listar();
                    case EDIT -> editar();
                    case DELETE -> eliminar();
                    case EXIT -> {
                        System.out.println( "Hasta luego." );
                        
                        return;
                    }
                }
            } catch ( IllegalArgumentException e ) {
                System.out.println( "Entrada inválida: " + e.getMessage() );
            }
        }
    }
    
    private void crear() {
        Usuario usuario = service.crear( leerDatos() );
        System.out.println( "Usuario creado: " + usuario.id() );
        logger.info( "Usuario creado: {}", usuario.id() );
    }
    
    private void listar() {
        List<Usuario> usuarios = service.listar();
        
        if ( usuarios.isEmpty() ) {
            System.out.println( "No hay usuarios." );
            
            return;
        }
        
        usuarios.forEach( usuario ->
            System.out.printf(
                "%s | %s %s | Tel: %s | Correo: %s | Edad: %d%n",
                usuario.id(),
                usuario.nombre(),
                usuario.apellidos(),
                usuario.telefono(),
                usuario.correo(),
                usuario.edad()
            )
        );
    }
    
    private void editar() {
        UUID id = UUID.fromString( leer( "UUID del usuario: " ) );
        
        if ( service.buscar( id ).isEmpty() ) {
            System.out.println( "Usuario no encontrado." );
            
            return;
        }
        
        service.editar( id, leerDatos() );
        System.out.println( "Usuario actualizado." );
        logger.info( "Usuario actualizado: {}", id );
    }
    
    private void eliminar() {
        UUID id = UUID.fromString( leer( "UUID del usuario: " ) );
        
        if ( service.eliminar( id ) ) {
            System.out.println( "Usuario eliminado." );
            logger.info( "Usuario eliminado: {}", id );
        } else {
            System.out.println( "Usuario no encontrado." );
        }
    }
    
    private UsuarioDatos leerDatos() {
        String nombre    = leer( "Nombre: " );
        String apellidos = leer( "Apellidos: " );
        String telefono  = leer( "Teléfono: " );
        String correo    = leer( "Correo: " );
        int    edad      = Integer.parseInt( leer( "Edad: " ) );
        
        return new UsuarioDatos( nombre, apellidos, telefono, correo, edad );
    }
    
    private String leer( String mensaje ) {
        System.out.print( mensaje );
        
        return scanner.nextLine().trim();
    }
}
