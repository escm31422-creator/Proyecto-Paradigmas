package Ecoevolve;

import java.util.ArrayList;
import java.util.List;

public class Humanidad {
    // Atributos privados (encapsulamiento)
    private double empatiaGlobal;
    private double concienciaAmbiental;
    private double desarrolloTecnologico;
    private double estabilidadSocial;
    private double saludMentalColectiva;
    private double polarizacion;
    private List<String> historialEstados;

    // Constructor vacío (valores iniciales neutros)
    public Humanidad() {
        this.empatiaGlobal = 50.0;
        this.concienciaAmbiental = 50.0;
        this.desarrolloTecnologico = 50.0;
        this.estabilidadSocial = 50.0;
        this.saludMentalColectiva = 50.0;
        this.polarizacion = 50.0;
        this.historialEstados = new ArrayList<>();
        registrarEstado(); // Guardar estado inicial
    }

    // Getters y Setters con validación (0-100)
    public double getEmpatiaGlobal() { return empatiaGlobal; }
    public void setEmpatiaGlobal(double valor) {
        this.empatiaGlobal = Math.max(0, Math.min(100, valor));
    }

    public double getConcienciaAmbiental() { return concienciaAmbiental; }
    public void setConcienciaAmbiental(double valor) {
        this.concienciaAmbiental = Math.max(0, Math.min(100, valor));
    }

    public double getDesarrolloTecnologico() { return desarrolloTecnologico; }
    public void setDesarrolloTecnologico(double valor) {
        this.desarrolloTecnologico = Math.max(0, Math.min(100, valor));
    }

    public double getEstabilidadSocial() { return estabilidadSocial; }
    public void setEstabilidadSocial(double valor) {
        this.estabilidadSocial = Math.max(0, Math.min(100, valor));
    }

    public double getSaludMentalColectiva() { return saludMentalColectiva; }
    public void setSaludMentalColectiva(double valor) {
        this.saludMentalColectiva = Math.max(0, Math.min(100, valor));
    }

    public double getPolarizacion() { return polarizacion; }
    public void setPolarizacion(double valor) {
        this.polarizacion = Math.max(0, Math.min(100, valor));
    }

    public List<String> getHistorialEstados() { return historialEstados; }

    // Método para aplicar impacto de una decisión
    public void aplicarImpacto(Decision d) {
        setEmpatiaGlobal(empatiaGlobal + d.getImpactoEmpatia());
        setConcienciaAmbiental(concienciaAmbiental + d.getImpactoAmbiente());
        setDesarrolloTecnologico(desarrolloTecnologico + d.getImpactoTecnologia());
        setEstabilidadSocial(estabilidadSocial + d.getImpactoEstabilidad());
        setSaludMentalColectiva(saludMentalColectiva + d.getImpactoSaludMental());
        setPolarizacion(polarizacion + d.getImpactoPolarizacion());
        equilibrarSistema(); // Ajustes automáticos después del impacto
        registrarEstado();
    }

    // Método para equilibrar el sistema (ejemplo: si un atributo es muy alto, reduce otro)
    public void equilibrarSistema() {
        // si la tecnología es muy alta, puede aumentar la polarización
        if (desarrolloTecnologico > 80) {
            setPolarizacion(polarizacion + 5);
        }
        // si la polarizacion es alta reduce la estabilidad
        if (polarizacion > 80) {
            setEstabilidadSocial(estabilidadSocial - 5);
        }
        // si salud mental es baja reduce empatía
        if (saludMentalColectiva < 20) {
            setEmpatiaGlobal(empatiaGlobal - 5);
        }
        //Si la consciencia ambiental es baja reduce la estabilidad social
        if (concienciaAmbiental < 20) {
            setEstabilidadSocial(estabilidadSocial - 5);
        }
    }

    // Verifica si la humanidad ha colapsado (cualquier atributo en 0 o 100 extremo)
    public boolean verificarColapso() {
        return empatiaGlobal <= 0 || concienciaAmbiental <= 0 || desarrolloTecnologico <= 0 ||
               estabilidadSocial <= 0 || saludMentalColectiva <= 0 || polarizacion >= 100;
    }

    // Guarda el estado actual 
    public void registrarEstado() {
        historialEstados.add(mostrarEstadoActual());
    }

    // Ajusta los rangos
    public void ajustarRangos() {
        setEmpatiaGlobal(empatiaGlobal);
        setConcienciaAmbiental(concienciaAmbiental);
        setDesarrolloTecnologico(desarrolloTecnologico);
        setEstabilidadSocial(estabilidadSocial);
        setSaludMentalColectiva(saludMentalColectiva);
        setPolarizacion(polarizacion);
    }

    // resumen de estado actual
    public String mostrarEstadoActual() {
        return String.format("Empatía: %.1f, Conciencia: %.1f, Tecnología: %.1f, Estabilidad: %.1f, Salud Mental: %.1f, Polarización: %.1f",
                empatiaGlobal, concienciaAmbiental, desarrolloTecnologico, estabilidadSocial, saludMentalColectiva, polarizacion);
    }

    @Override
    public String toString() {
        return "Humanidad{" +
                "empatiaGlobal=" + empatiaGlobal +
                ", concienciaAmbiental=" + concienciaAmbiental +
                ", desarrolloTecnologico=" + desarrolloTecnologico +
                ", estabilidadSocial=" + estabilidadSocial +
                ", saludMentalColectiva=" + saludMentalColectiva +
                ", polarizacion=" + polarizacion +
                "}";
    }
}