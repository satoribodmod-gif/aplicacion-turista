package model;

/**
 * Representa a una persona o empresa externa que presta servicios a la agencia.
 * Guarda el nombre de la empresa y el servicio que entrega.
 */


public class ColaboradorExterno extends EntidadAgencia implements Registrable{

    private String empresa;
    private String servicioPrestado;

    public ColaboradorExterno(String codigo, String nombre, String empresa, String servicioPrestado) {
        super(codigo, nombre);
        setEmpresa(empresa);
        setServicioPrestado(servicioPrestado);
    }

    public String getEmpresa() {

        return empresa;
    }

    public void setEmpresa(String empresa) {

        if (empresa == null || empresa.isBlank()) {
            throw new IllegalArgumentException("La empresa no puede estar vacía.");
        }
        this.empresa = empresa.trim();
    }

    public String getServicioPrestado() {

        return servicioPrestado;
    }

    public void setServicioPrestado(String servicioPrestado) {

        if (servicioPrestado == null || servicioPrestado.isBlank()) {
            throw new IllegalArgumentException("El servicio prestado no puede estar vacío.");
        }
        this.servicioPrestado = servicioPrestado.trim();
    }

    @Override
    public String mostrarResumen() {
        return mostrarDatosBase()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicioPrestado;
    }


}
