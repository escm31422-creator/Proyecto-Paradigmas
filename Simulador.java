import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Simulador {
    private Humanidad humanidad;
    private List<Decision> decisionesDisponibles;
    private int turno;

    public Simulador() {
        humanidad = new Humanidad();
        decisionesDisponibles = new ArrayList<>();
        inicializarDecisiones();
        turno = 0;
    }

    private void inicializarDecisiones() {
        // Aquí creas las decisiones que el jugador podrá tomar
        decisionesDisponibles.add(new Decision("Invertir en educación",
                "Aumenta la empatía y la tecnología, pero cuesta recursos.",
                10, 0, 5, 5, 8, -3));

        decisionesDisponibles.add(new Decision("Promover energías limpias",
                "Mejora la conciencia ambiental, pero ralentiza la tecnología.",
                2, 15, -3, 4, 3, -2));

        decisionesDisponibles.add(new Decision("Recortar impuestos",
                "Aumenta la estabilidad social a corto plazo, pero aumenta la polarización.",
                -5, -5, 0, 10, -2, 10));

        // Añade más decisiones según necesites
    }

    public void jugar() {
        Scanner sc = new Scanner(System.in);
        while (!humanidad.verificarColapso() && turno < 10) { // 10 turnos máx
            System.out.println("\n=== TURNO " + (turno+1) + " ===");
            System.out.println(humanidad.mostrarEstadoActual());

            System.out.println("\nDecisiones disponibles:");
            for (int i = 0; i < decisionesDisponibles.size(); i++) {
                System.out.println((i+1) + ". " + decisionesDisponibles.get(i).getNombre());
            }

            System.out.print("Elige una opción: ");
            int opcion = sc.nextInt() - 1;

            if (opcion >= 0 && opcion < decisionesDisponibles.size()) {
                Decision elegida = decisionesDisponibles.get(opcion);
                elegida.mostrarDecision();
                humanidad.aplicarImpacto(elegida);
                turno++;
            } else {
                System.out.println("Opción inválida.");
            }
        }

        if (humanidad.verificarColapso()) {
            System.out.println("\n¡LA HUMANIDAD HA COLAPSADO! Game Over.");
        } else {
            System.out.println("\n¡Sobreviviste 10 turnos! Eres un gran líder.");
        }
        sc.close();
    }

    public static void main(String[] args) {
        Simulador juego = new Simulador();
        juego.jugar();
    }
}