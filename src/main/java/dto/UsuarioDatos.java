package dto;

public record UsuarioDatos(String nombre, String apellidos, String telefono, String correo, int edad) {
    public UsuarioDatos {
        if ( nombre == null ||
            nombre.isBlank() ||
            apellidos == null ||
            apellidos.isBlank() ||
            telefono == null ||
            telefono.isBlank() ||
            correo == null ||
            correo.isBlank()
        ) {
            throw new IllegalArgumentException( "Todos los campos son obligatorios." );
        }
        
        if ( edad < 0 || edad > 150 ) {
            throw new IllegalArgumentException( "La edad debe estar entre 0 y 150." );
        }
        
        if ( telefono.length() != 10 ) {
            throw new IllegalArgumentException( "El teléfono debe tener 10 dígitos." );
        }
        
        if ( !correo.matches( "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$" ) ) {
            throw new IllegalArgumentException( "El correo electrónico no es válido." );
        }
        
        nombre = nombre.trim();
        apellidos = apellidos.trim();
        telefono = telefono.trim();
        correo = correo.trim();
    }
}