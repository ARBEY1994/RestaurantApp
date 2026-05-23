public class Chef extends Persona {
    private String especialidad;
    private int aniosExperiencia;

    public Chef(String nombre, int edad, String telefono, String especialidad, int aniosExperiencia) {
        super(nombre, edad, telefono);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public void mostrar() {
        System.out.println("--- CHEF ---");
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Tel: " + telefono);
        System.out.println("Especialidad: " + especialidad + " | Experiencia: " + aniosExperiencia + " anios");
        System.out.println();
    }
}
