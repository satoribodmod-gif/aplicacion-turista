package model;

public class ColaboradorExterno extends EntidadAgencia implements Registrable{

    private String empresa;
    private String servicioPrestado;

    public ColaboradorExterno(String codigo, String nombre, String empresa, String servicioPrestado) {
        super(codigo, nombre);
        this.empresa = empresa;
        this.servicioPrestado = servicioPrestado;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getServicioPrestado() {
        return servicioPrestado;
    }

    public void setServicioPrestado(String servicioPrestado) {
        this.servicioPrestado = servicioPrestado;
    }

    @Override
    public String mostrarResumen() {
        return mostrarDatosBase()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicioPrestado;
    }


}
