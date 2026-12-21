package util;

/**
 * @author Jesus V. G. on 20-12-2026
 */
public enum Actions {
    CREATE( 1, "Crear usuario" ),
    LIST( 2, "Listar usuarios" ),
    EDIT( 3, "Editar usuario" ),
    DELETE( 4, "Eliminar usuario" ),
    EXIT( 0, "Salir" );
    
    private final int    option;
    private final String description;
    
    Actions( int option, String description ) {
        this.option = option;
        this.description = description;
    }
    
    public int getOption() {
        return option;
    }
    
    public String getDescription() {
        return description;
    }
    
    public static java.util.Optional<Actions> fromOption( int option ) {
        for ( Actions action : values() ) {
            if ( action.option == option ) {
                return java.util.Optional.of( action );
            }
        }
        
        return java.util.Optional.empty();
    }
}
