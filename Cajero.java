public class Cajero extends Persona {
    private double totalFacturado;
    private String turno;

    public Cajero(String nombre, int edad, String telefono, double totalFacturado, String turno) {
        super(nombre, edad, telefono);
        this.totalFacturado = totalFacturado;
        this.turno = turno;
    }

    @Override
    public void mostrar() {
        System.out.println("--- CAJERO ---");
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Tel: " + telefono);
        System.out.println("Total Facturado: $" + totalFacturado + " | Turno: " + turno);
        System.out.println();
    }
}
