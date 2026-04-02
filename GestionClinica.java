

import java.io.BufferedReader;
import java.io.FileReader;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class GestionClinica {

    private ArrayList<Animal> pacientes = new ArrayList<>();

    public void atender(String nombre) {
        Perro p = new Perro(nombre);
        pacientes.add(p);

        p.hacerSonido(); 
        p.vacunar();

        guardarArchivo(nombre);
    }

    public void atender(String nombre, String raza) {
        System.out.println("Atendiendo a " + nombre + " de raza " + raza);

        Perro p = new Perro(nombre);
        pacientes.add(p);

        p.hacerSonido();
        p.vacunar();

        guardarArchivo(nombre + " - " + raza);
    }



    public void mostrarSala() {
        System.out.println("\n Sala:");
        for (Animal a : pacientes) {
            System.out.println("- " + a.getNombre());
        }
    }

    public void reporteAdmin() {
        System.out.println("\n Total pacientes: " + pacientes.size());
    }

    public void agregarMedalla() {
        System.out.println(" Medalla agregada");
    }

    private void guardarArchivo(String nombre) {
        try {
            FileWriter fw = new FileWriter("pacientes.txt", true);
            fw.write(nombre + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar archivo");
        }
    }


public void leerArchivo() {
    System.out.println("\n--- REGISTRO DE PACIENTES ---");

    try (BufferedReader br = new BufferedReader(new FileReader("pacientes.txt"))) {

        String linea;
        int i = 1;

        while ((linea = br.readLine()) != null) {
            System.out.println(i++ + ". " + linea);
        }

    } catch (IOException e) {
        System.out.println("No se pudo leer el archivo o está vacio");
    }
}

}

