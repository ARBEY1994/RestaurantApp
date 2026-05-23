public class Cliente extends Persona {
    private int numeroPedidos;
    private String preferenciaAlimentaria;

    public Cliente(String nombre, int edad, String telefono, int numeroPedidos, String preferenciaAlimentaria) {
        super(nombre, edad, telefono);
        this.numeroPedidos = numeroPedidos;
        this.preferenciaAlimentaria = preferenciaAlimentaria;
    }

    @Override
    public void mostrar() {
        System.out.println("--- CLIENTE ---");
        System.out.println("Nombre: " + nombre + " | Edad: " + edad + " | Tel: " + telefono);
        System.out.println("Pedidos: " + numeroPedidos + " | Preferencia: " + preferenciaAlimentaria);
        System.out.println();
    }
}
