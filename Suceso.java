package Ecoevolve;

public abstract class Suceso {

    protected String nombre;
    protected String descripcion;
    protected double impactoEmpatia;
    protected double impactoAmbiente;
    protected double impactoTecnologia;
    protected double impactoEstabilidad;
    protected double impactoSaludMental;
    protected double impactoPolarizacion;

    // Constructor vacío
    public Suceso() {}

    // Constructor completo
    public Suceso(String nombre, String descripcion,
                  double impactoEmpatia, double impactoAmbiente,
                  double impactoTecnologia, double impactoEstabilidad,
                  double impactoSaludMental, double impactoPolarizacion) {

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.impactoEmpatia = impactoEmpatia;
        this.impactoAmbiente = impactoAmbiente;
        this.impactoTecnologia = impactoTecnologia;
        this.impactoEstabilidad = impactoEstabilidad;
        this.impactoSaludMental = impactoSaludMental;
        this.impactoPolarizacion = impactoPolarizacion;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getImpactoEmpatia() { return impactoEmpatia; }
    public void setImpactoEmpatia(double impactoEmpatia) { this.impactoEmpatia = impactoEmpatia; }

    public double getImpactoAmbiente() { return impactoAmbiente; }
    public void setImpactoAmbiente(double impactoAmbiente) { this.impactoAmbiente = impactoAmbiente; }

    public double getImpactoTecnologia() { return impactoTecnologia; }
    public void setImpactoTecnologia(double impactoTecnologia) { this.impactoTecnologia = impactoTecnologia; }

    public double getImpactoEstabilidad() { return impactoEstabilidad; }
    public void setImpactoEstabilidad(double impactoEstabilidad) { this.impactoEstabilidad = impactoEstabilidad; }

    public double getImpactoSaludMental() { return impactoSaludMental; }
    public void setImpactoSaludMental(double impactoSaludMental) { this.impactoSaludMental = impactoSaludMental; }

    public double getImpactoPolarizacion() { return impactoPolarizacion; }
    public void setImpactoPolarizacion(double impactoPolarizacion) { this.impactoPolarizacion = impactoPolarizacion; }

    // Método base
    public void mostrarSuceso() {
        System.out.println(nombre + ": " + descripcion);
        System.out.println("Impactos: Empatía " + impactoEmpatia +
                ", Ambiente " + impactoAmbiente +
                ", Tecnología " + impactoTecnologia +
                ", Estabilidad " + impactoEstabilidad +
                ", Salud Mental " + impactoSaludMental +
                ", Polarización " + impactoPolarizacion);
    }

    @Override
    public String toString() {
        return "Suceso{nombre='" + nombre + "'}";
    }
}