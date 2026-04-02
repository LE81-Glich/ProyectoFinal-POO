

public class Perro extends Animal implements Vacunable {

    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau!");
    }

    @Override
    public void vacunar() {
        System.out.println(nombre + " ha sido vacunado.");

    }
}