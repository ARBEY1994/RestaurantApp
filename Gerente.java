public class Gerente extends Persona {
    private String turno;
    private double salario;

    public Gerente(String nombre, int edad, String telefono, String turno, double salario) {
        super(nombre, edad, telefono);
        this.turno = turno;
        this.salario = salario;
    }

    @Override
    public void mostrar() {
        System.out.println("--- GERENTE ---");
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Tel: " + telefono);
        System.out.println("Turno: " + turno + " | Salario: $" + salario);
        System.out.println();
    }
}
