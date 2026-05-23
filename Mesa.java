public class Mesa {
    private int numero;
    private int capacidad;
    private boolean ocupada;
    private String ubicacion;
    private String estado;

    public Mesa(int numero, int capacidad, boolean ocupada, String ubicacion, String estado) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.ocupada = ocupada;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public void mostrar() {
        System.out.println("--- MESA ---");
        System.out.println("Numero: " + numero + " | Capacidad: " + capacidad + " personas");
        System.out.println("Ocupada: " + (ocupada ? "Si" : "No") + " | Ubicacion: " + ubicacion + " | Estado: " + estado);
        System.out.println();
    }
}
