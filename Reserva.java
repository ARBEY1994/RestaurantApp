public class Reserva {
    private String codigoReserva;
    private String nombreCliente;
    private String fecha;
    private int numeroPersonas;
    private String hora;

    public Reserva(String codigoReserva, String nombreCliente, String fecha, int numeroPersonas, String hora) {
        this.codigoReserva = codigoReserva;
        this.nombreCliente = nombreCliente;
        this.fecha = fecha;
        this.numeroPersonas = numeroPersonas;
        this.hora = hora;
    }

    public void mostrar() {
        System.out.println("--- RESERVA ---");
        System.out.println("Codigo: " + codigoReserva + " | Cliente: " + nombreCliente);
        System.out.println("Fecha: " + fecha + " | Hora: " + hora + " | Personas: " + numeroPersonas);
        System.out.println();
    }
}
