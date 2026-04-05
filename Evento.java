package Ecoevolve;

import java.util.ArrayList;

public class Evento extends Suceso {

    private ArrayList<Decision> decisiones; // Lista de decisiones del evento

    public Evento() {
        decisiones = new ArrayList<>();
    }

    public Evento(String nombre, String descripcion,
                  double impactoEmpatia, double impactoAmbiente,
                  double impactoTecnologia, double impactoEstabilidad,
                  double impactoSaludMental, double impactoPolarizacion) {
        super(nombre, descripcion, impactoEmpatia, impactoAmbiente, impactoTecnologia,
              impactoEstabilidad, impactoSaludMental, impactoPolarizacion);
        decisiones = new ArrayList<>();
    }

    // Método para agregar una decisión al evento
    public void agregarDecision(Decision decision) {
        decisiones.add(decision);
    }

    // Obtener la lista de decisiones
    public ArrayList<Decision> getDecisiones() {
        return decisiones;
    }
}
