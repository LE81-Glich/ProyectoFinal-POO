


import java.util.Scanner;

public class Trivia {

    private static boolean salir = false;

    public static void jugar(Scanner sc, GestionClinica clinica) {
        System.out.println("\n DESAFÍO DE LA VETERINARIA ");
        int puntos = 0;
        salir = false;

        puntos += hacerPregunta(sc, "1. Qué dulce es PELIGROSO para los perros?", 
            "a) Manzana \nb) Chocolate \nc) Pera", "b", 
            "Correcto! El chocolate daña su corazón", "Pista: Es un dulce oscuro muy famoso");
            if (salir) return;

        puntos += hacerPregunta(sc, "2. Qué significa que muevan la cola rápido?", 
            "a) Tienen miedo\nb) Estan felices\nc) Tienen sueño", "b", 
            "Exacto! Es su señal de alegría", "Pista: Lo hacen cuando llegas a casa");
            if (salir) return;

        puntos += hacerPregunta(sc, "3. Para qué sirven las vacunas?", 
            "a) Para dormir \nb) Escudo contra virus \nc) Para saltar", "b", 
            "Súper! Son sus defensas contra enfermedades", "Pista: Funcionan como un escudo invisible");
            if (salir) return;

        puntos += hacerPregunta(sc, "4. Qué debemos limpiar para evitar mal aliento?", 
            "a) Las orejas\nb) Las patas\nc) Los dientes", "c", 
            "Bien! El cepillado dental es muy importante", "Pista: Es lo que usas para masticar la comida");
            if (salir) return;

        puntos += hacerPregunta(sc, "5. Qué debes hacer si un perro se lastima?", 
            "a) Calma y limpiar con agua\nb) Gritar fuerte\nc) Darle un postre", "a", 
            "Excelente! La calma ayuda a que el perro no se asuste.", "Pista: Chloe dice que la tranquilidad cura tanto como la medicina");
            if (salir) return;

        if (puntos == 5) {
            System.out.println("\n GANASTE UNA MEDALLA DE EXPERTO!");
            clinica.agregarMedalla();
        }
         System.out.println("\nPuntaje final: " + puntos + "/5");
    }


private static int hacerPregunta(Scanner sc, String p, String ops, String corr, String exito, String pista) {

    while (true) {
        System.out.println("\n" + p + "\n" + ops);
        System.out.print("Tu respuesta (a/b/c o 'salir'): ");

        String r = sc.nextLine().toLowerCase();

        // SALIR
        if (r.equals("salir")) {
            System.out.println("Saliendo del cuestionario...");
            salir = true;
            return 0; 
        }

        // VALIDACIÓN
        if (!r.equals("a") && !r.equals("b") && !r.equals("c")) {
            System.out.println("Opcion invalida.");
            System.out.println(pista);
            continue;
        }

        if (r.equals(corr)) {
            System.out.println("- Bien - " + exito);
            return 1;
        } else {
            System.out.println("Intentalo de nuevo! " + pista);
            System.out.print("Quieres reintentar? (s/n): ");
            if (sc.nextLine().equalsIgnoreCase("n")) return 0;
        }
    }
}
}



