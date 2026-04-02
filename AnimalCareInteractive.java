


import java.util.Scanner;

public class AnimalCareInteractive {

    public static void main(String[] args) {
        GestionClinica clinica = new GestionClinica();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;



        System.out.println("\n==========================================");
        System.out.println("--  Bienvenido a AnimalCareInteractive  --");
        System.out.println("==========================================");


        do {
            System.out.println("\n--- MENU VETERINARIO ---");
            System.out.println("1) Salud");
            System.out.println("2) Nutricion");
            System.out.println("3) Higiene");            
            System.out.println("4) Lenguaje");
            System.out.println("5) Primeros Auxilios");
            System.out.println("6) Atender Paciente");
            System.out.println("7) Sala");
            System.out.println("8) Informe Admin");
            System.out.println("9) Preguntas");
            System.out.println("0) Salir");
            System.out.print("Elige una opcion: ");


            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {

                    case 1 -> {Salud.mostrar();
                                     pausar(sc);}

                    case 2 -> {Nutricion.mostrar();
                                         pausar(sc);}

                    case 3 -> {Higiene.mostrar();
                                        pausar(sc);}

                    case 4 -> {Lenguaje.mostrar();
                                        pausar(sc);}

                    case 5 -> {PrimerosAuxilios.mostrar();
                                                pausar(sc);}

                   
                    case 6 -> {
                          System.out.print("Nombre del perrito: ");
                          String nombre = sc.nextLine();

                          System.out.print("Raza del perrito: ");
                          String raza = sc.nextLine();
                          clinica.atender(nombre, raza); 
                          pausar(sc);
                        }

                    case 7 -> {clinica.mostrarSala();  
                    pausar(sc);
                }                 

                    case 8 ->{  clinica.reporteAdmin();
                    clinica.leerArchivo();
                    pausar(sc);
                    }

                    case 9 -> {Trivia.jugar(sc, clinica); 
                               pausar(sc);  }                

                    case 0 ->{ 
                    System.out.println("--- ADIOS! CUIDA MUCHO A TUS MASCOTAS ---\n");
                    System.out.println("Alumn@: Luis Enrique Rangel V.");
                    System.out.println("Maestr@: Claudia Gabriel Tona Castro");
                    System.out.println("Universidad: Universidad Autonoma de Baja California");

                    } 
                    default -> System.out.println("Opción no válida");
                }
            } 
            
            
            catch (Exception e) {
                System.out.println(" Por favor, usa números del menú");
            }
        } while (opcion != 0);
    }


        public static void pausar(Scanner sc) {
        System.out.println("\nPresiona ENTER para volver al menu...");
        sc.nextLine();
    }

}           



