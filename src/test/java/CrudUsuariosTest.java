import dao.UsuarioMemoriaDao;
import dto.UsuarioDatos;
import java.util.UUID;
import model.Usuario;
import service.UsuarioService;
import util.Actions;
import util.UsuariosEjemplo;

public class CrudUsuariosTest {
    public static void main( String[] args ) {
        comprobar( Actions.fromOption( 1 ).orElseThrow() == Actions.CREATE );
        comprobar( Actions.fromOption( -1 ).isEmpty() );
        comprobar( Actions.fromOption( 0 ).orElseThrow() == Actions.EXIT );

        UsuarioService service = new UsuarioService( new UsuarioMemoriaDao() );
        UsuariosEjemplo.cargar( service );
        comprobar( service.listar().size() == 2 );
        UsuarioDatos datos = new UsuarioDatos( "María", "López", "1234567890", "maria@example.com", 30 );
        Usuario creado = service.crear( datos );
        comprobar( service.buscar( creado.id() ).orElseThrow().nombre().equals( "María" ) );
        UsuarioDatos editado = new UsuarioDatos( "Rosa", "López", "1234567891", "rosa@example.com.mx.gob", 31 );
        comprobar( service.editar( creado.id(), editado ).orElseThrow().id().equals( creado.id() ) );
        comprobar( service.buscar( creado.id() ).orElseThrow().nombre().equals( "Rosa" ) );
        comprobar( service.listar().size() == 3 );
        UUID inexistente = UUID.randomUUID();
        comprobar( service.editar( inexistente, datos ).isEmpty() );
        comprobar( !service.eliminar( inexistente ) );
        comprobar( service.eliminar( creado.id() ) );
        comprobar( service.buscar( creado.id() ).isEmpty() );
        try {
            new UsuarioDatos( " ", "López", "123", "a@b.com", 30 );
            throw new AssertionError( "Se aceptó un nombre vacío" );
        } catch ( IllegalArgumentException esperado ) {
        }
        try {
            new UsuarioDatos( "Ana", "López", "123", "a@b.com", -1 );
            throw new AssertionError( "Se aceptó una edad inválida" );
        } catch ( IllegalArgumentException esperado ) {
        }
        System.out.println( "Pruebas del CRUD correctas." );
    }

    private static void comprobar( boolean condicion ) {
        if ( !condicion ) {
            throw new AssertionError( "Falló una comprobación" );
        }
    }
}