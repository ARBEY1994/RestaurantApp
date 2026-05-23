public class Plato {
    private String nombre;
    private String categoria;
    private double precio;
    private boolean disponible;
    private String descripcion;

    public Plato(String nombre, String categoria, double precio, boolean disponible, String descripcion) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.disponible = disponible;
        this.descripcion = descripcion;
    }

    public void mostrar() {
        System.out.println("--- PLATO ---");
        System.out.println("Nombre: " + nombre + " | Categoria: " + categoria);
        System.out.println("Precio: $" + precio + " | Disponible: " + (disponible ? "Si" : "No"));
        System.out.println("Descripcion: " + descripcion);
        System.out.println();
    }
}
