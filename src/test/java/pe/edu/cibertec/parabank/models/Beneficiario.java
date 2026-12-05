package pe.edu.cibertec.parabank.models;

import static java.util.Objects.requireNonNullElse;

public record Beneficiario(String nombre, String direccion, String ciudad, String estado,
                           String codigoPostal, String telefono, String cuenta,
                           String verificacionCuenta, String monto) {

    public Beneficiario {
        nombre = requireNonNullElse(nombre, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        cuenta = requireNonNullElse(cuenta, "");
        verificacionCuenta = requireNonNullElse(verificacionCuenta, "");
        monto = requireNonNullElse(monto, "");
    }
}
