package model;

import exception.RutInvalidoException;

/**
 * Representa a un cliente que puede reservar tours.
 */

public class Cliente extends Persona {

    private String codigoCliente;
    private String correo;

    public Cliente(
            String nombres,
            String apellidos,
            String rut,
            Direccion direccion,
            String codigoCliente,
            String correo
    ) throws RutInvalidoException {
        super(nombres, apellidos, rut, direccion);
        setCodigoCliente(codigoCliente);
        setCorreo(correo);
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        if (codigoCliente == null || codigoCliente.isBlank()) {
            throw new IllegalArgumentException("El código del cliente no puede estar vacío.");
        }
        this.codigoCliente = codigoCliente.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }
        this.correo = correo.trim();
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Código cliente: " + codigoCliente
                + " | Correo: " + correo;
    }
}
