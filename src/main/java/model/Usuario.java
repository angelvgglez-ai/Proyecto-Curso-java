package model;

import java.util.UUID;

public record Usuario( UUID id, String nombre, String apellidos, String telefono, String correo, int edad ) {
}