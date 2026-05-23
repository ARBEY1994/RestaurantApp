public abstract class Persona {
    protected String nombre;
    protected int edad;
    protected String telefono;

    public Persona(String nombre, int edad, String telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
    }

    public abstract void mostrar();
}
