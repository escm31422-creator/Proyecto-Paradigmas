package Ecoevolve;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulador {

    private Humanidad humanidad;
    private List<Evento> eventos;
    private List<Decision> decisionesUniversales;
    private int turno;
    private Random random;

    public Simulador() {
        humanidad = new Humanidad();
        eventos = new ArrayList<>();
        decisionesUniversales = new ArrayList<>();
        random = new Random();
        turno = 0;

        inicializarEventos();
        inicializarDecisionesUniversales();
    }

    private void inicializarEventos() {
        eventos.add(new Evento("Crisis climática", "Tormentas y sequías afectan al mundo.", -30, 30, 0, -25, -20, 20));
        eventos.add(new Evento("Revolución tecnológica", "Nuevas tecnologías disruptivas.", 0, -20, 40, 0, -15, 10));
        eventos.add(new Evento("Epidemia", "Un virus se propaga rápidamente.", -35, -20, 0, -30, -30, 15));
        eventos.add(new Evento("Protestas sociales", "El pueblo exige cambios inmediatos.", 25, 0, 0, -25, 20, -30));
        eventos.add(new Evento("Inversión extranjera", "Se recibe inversión masiva.", 0, 0, 35, 25, 0, 10));
        eventos.add(new Evento("Avance en educación", "Programas educativos masivos.", 30, 0, 25, 20, 25, 0));
        eventos.add(new Evento("Conflicto internacional", "Tensiones con otros países.", -20, -15, 10, -25, -10, 35));
        eventos.add(new Evento("Innovación en salud", "Nuevo tratamiento médico importante.", 15, 0, 20, 10, 35, 0));
    }

    private void inicializarDecisionesUniversales() {
        decisionesUniversales.add(new Decision("Educación", "Incrementa empatía y estabilidad", 
                30, 0, 10, 25, 20, -15));

        decisionesUniversales.add(new Decision("Tecnología", "Incrementa tecnología pero puede afectar bienestar", 
                0, -10, 40, 0, -20, 15));

        decisionesUniversales.add(new Decision("Bienestar", "Mejora salud mental y empatía", 
                25, 0, 10, 15, 35, -10));
    }

    public void jugar() {
        while (!humanidad.verificarColapso() && turno < 8) {
            Evento evento = eventos.get(random.nextInt(eventos.size()));

            String mensajeEvento = "TURNO " + (turno + 1) + ":\n" +
                    evento.getNombre() + "\n" + evento.getDescripcion() +
                    "\n\nEstado actual:\n" + humanidad.mostrarEstadoActual();

            String[] opciones = new String[decisionesUniversales.size()];
            for (int i = 0; i < decisionesUniversales.size(); i++) {
                Decision d = decisionesUniversales.get(i);
                opciones[i] = d.getNombre();
            }

            int eleccion = JOptionPane.showOptionDialog(
                    null,
                    mensajeEvento,
                    "Elige tu acción",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (eleccion >= 0 && eleccion < decisionesUniversales.size()) {
                Decision elegida = decisionesUniversales.get(eleccion);
                humanidad.aplicarImpacto(elegida);
            }

            turno++;
        }

        if (humanidad.verificarColapso()) {
            JOptionPane.showMessageDialog(null, "¡LA HUMANIDAD HA COLAPSADO! Game Over.");
        } else {
            JOptionPane.showMessageDialog(null, "¡Sobreviviste 8 turnos! Eres un gran líder.");
        }
    }

    public static void main(String[] args) {
        Simulador juego = new Simulador();
        juego.jugar();
    }
}