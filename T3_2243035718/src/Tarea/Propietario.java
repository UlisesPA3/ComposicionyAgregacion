package Tarea;

public class Propietario {

    private String nombreProprietario;
    private String rfc;

    public Propietario() {
    }

    public Propietario(String nombreProprietario, String rfc) {
        this.nombreProprietario = nombreProprietario;
        this.rfc = rfc;
    }

    public String getNombreProprietario() {
        return nombreProprietario;
    }

    public void setNombreProprietario(String nombreProprietario) {
        this.nombreProprietario = nombreProprietario;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    @Override
    public String toString() {
        return "Propietario: " + nombreProprietario + "(RFC: " + rfc + ")";
    }
}
