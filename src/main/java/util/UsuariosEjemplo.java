package util;

import dto.UsuarioDatos;
import service.UsuarioService;

public final class UsuariosEjemplo {
    private UsuariosEjemplo() {
    }

    public static void cargar( UsuarioService service ) {
        service.crear( new UsuarioDatos( "Ana", "García", "5551234567", "ana@example.com", 28 ) );
        service.crear( new UsuarioDatos( "Luis", "Pérez", "5557654321", "luis@example.com", 35 ) );
    }
}