import java.util.Scanner;

public class CasoDetective {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String nombre, seguir;
        int pistas = 0, opcion;
        boolean casoResuelto = false;

        System.out.print(
            "===================================\n" +
            " DESPACHO HOLMES & ASOCIADOS\n" +
            " Caso #1: HIDDEN\n" +
            "===================================\n" +
            "Detective, ¿cuál es tu nombre? ");

        nombre = teclado.nextLine();
        System.out.println("\nCuantos años tienes:");
        int edad = teclado.nextInt();

        if (edad < 12) {
            System.out.println("Eres muy joven para ser detective");
        } else if (edad >= 12 && edad <= 17) {
            System.out.println("Puedes ser detective junior");
        } else if (edad >= 18 && edad <= 59) {
            System.out.println("¡Bienvenido al equipo de detectives!");
        } else {
            System.out.println("Detective senior con experiencia");
        }

        if( edad>=12){
            do {
                System.out.println("\nTu misión: resolver el caso HIDDEN.\nNecesitas al menos 3 pistas.");
                System.out.print(
                    "\n--- MENÚ DEL DETECTIVE ---\n" +
                    "1. Buscar pistas\n" +
                    "2. Interrogar sospechosos\n" +
                    "3. Resolver el caso\n" +
                    "Elige una opción (1-3): ");

                opcion = teclado.nextInt();
                teclado.nextLine();
                switch (opcion) {

                    case 1:
                        if (pistas > 0) {
                            System.out.println("\nYa encontraste todas las pistas.");
                            break;
                        }

                        System.out.println("\n BUSCANDO PISTAS...");
                        String[] evidencias = {
                            "Huella digital en la ventana",
                            "Copa de vino con residuos",
                            "Nota rasgada en el escritorio",
                            "Cuchillo en la cocina"
                        };

                        int i = 0;
                        while (i < evidencias.length) {
                            System.out.println("Pista #" + (++pistas) + ": " + evidencias[i++]);
                        }

                        System.out.println("Total de pistas: " + pistas);
                        break;

                    case 2:
                        System.out.println("\n INTERROGATORIOS");
                        String[] sospechosos = {
                            "James Barnes", "Aurelio Vásquez",
                            "Victoria Reyes", "Bruno Quiroga"
                        };

                        for (int j = 0; j < sospechosos.length; j++)
                            System.out.println("Interrogando a: " + sospechosos[j] + "\n -> Dice que es inocente...");
                        break;

                    case 3:
                        System.out.println("\n RESOLUCIÓN DEL CASO");

                        if (pistas >= 3) {
                            System.out.println("¡Tienes suficientes pistas!\n" +
                                "El culpable es: Aurelio Vásquez\n" +
                                "¡CASO RESUELTO, detective " + nombre + "!");
                            casoResuelto = true;
                        } else if (pistas >= 1) {
                            System.out.println("Tienes " + pistas + " pista(s). Necesitas 3.\n¡Sigue investigando!");
                        } else {
                        System.out.println("No tienes ninguna pista.\nVe a buscar pistas primero.");
                        }
                        break;

                    default:
                        System.out.println("Opción no válida");
                }

            } while (!casoResuelto);
            System.out.println("\nGracias por jugar, " + nombre + ". Caso cerrado.");
            teclado.close();
           
        }
    }
}
