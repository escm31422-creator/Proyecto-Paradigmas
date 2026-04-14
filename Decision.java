package Ecoevolve;

public class Decision extends Suceso {

    // Constructor vacío
    public Decision() {}

    // Constructor que usa el de la clase padre
    public Decision(String nombre, String descripcion,
                    double impactoEmpatia, double impactoAmbiente,
                    double impactoTecnologia, double impactoEstabilidad,
                    double impactoSaludMental, double impactoPolarizacion) {

        super(nombre, descripcion,
              impactoEmpatia, impactoAmbiente,
              impactoTecnologia, impactoEstabilidad,
              impactoSaludMental, impactoPolarizacion);
    }

    public void mostrarDecision() {
        System.out.println(getNombre() + ": " + getDescripcion());
        System.out.println("Impactos: Empatía " + getImpactoEmpatia() +
                ", Ambiente " + getImpactoAmbiente() +
                ", Tecnología " + getImpactoTecnologia() +
                ", Estabilidad " + getImpactoEstabilidad() +
                ", Salud Mental " + getImpactoSaludMental() +
                ", Polarización " + getImpactoPolarizacion());
    }

    @Override
    public String toString() {
        return "Decision{nombre='" + getNombre() + "'}";
    }
}