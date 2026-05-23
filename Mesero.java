public class Mesero extends Persona {
    private int numeroMesas;
    private double propinas;

    public Mesero(String nombre, int edad, String telefono, int numeroMesas, double propinas) {
        super(nombre, edad, telefono);
        this.numeroMesas = numeroMesas;
        this.propinas = propinas;
    }

    @Override
    public void mostrar() {
        System.out.println("--- MESERO ---");
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Tel: " + telefono);
        System.out.println("Mesas atendidas: " + numeroMesas + " | Propinas: $" + propinas);
        System.out.println();
    }
}
