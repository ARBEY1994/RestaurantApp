public class Main {
    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   SISTEMA DE GESTION - RESTAURANTE EL   ");
        System.out.println("              BUEN SABOR                  ");
        System.out.println("==========================================\n");

        // ===== 5 CLIENTES =====
        System.out.println("========== CLIENTES ==========");
        Cliente c1 = new Cliente("Ana Garcia", 28, "3001234567", 15, "Vegetariana");
        Cliente c2 = new Cliente("Luis Martinez", 35, "3109876543", 8, "Sin gluten");
        Cliente c3 = new Cliente("Maria Lopez", 42, "3205551234", 22, "Omnivora");
        Cliente c4 = new Cliente("Carlos Ruiz", 19, "3154445566", 3, "Vegana");
        Cliente c5 = new Cliente("Sofia Torres", 31, "3007778899", 11, "Sin lactosa");
        c1.mostrar();
        c2.mostrar();
        c3.mostrar();
        c4.mostrar();
        c5.mostrar();

        // ===== 5 CHEFS =====
        System.out.println("========== CHEFS ==========");
        Chef ch1 = new Chef("Pedro Ramirez", 45, "3201112233", "Italiana", 20);
        Chef ch2 = new Chef("Laura Sanchez", 38, "3103334455", "Francesa", 15);
        Chef ch3 = new Chef("Jorge Morales", 52, "3006667788", "Colombiana", 28);
        Chef ch4 = new Chef("Diana Castillo", 29, "3159990011", "Japonesa", 7);
        Chef ch5 = new Chef("Andres Vargas", 41, "3202223344", "Mediterranea", 18);
        ch1.mostrar();
        ch2.mostrar();
        ch3.mostrar();
        ch4.mostrar();
        ch5.mostrar();

        // ===== 5 MESEROS =====
        System.out.println("========== MESEROS ==========");
        Mesero me1 = new Mesero("Valentina Diaz", 24, "3105556677", 6, 85000.0);
        Mesero me2 = new Mesero("Santiago Gomez", 27, "3208889900", 8, 120000.0);
        Mesero me3 = new Mesero("Camila Herrera", 22, "3011112233", 5, 65000.0);
        Mesero me4 = new Mesero("Felipe Jimenez", 30, "3154445566", 7, 95000.0);
        Mesero me5 = new Mesero("Natalia Perez", 26, "3207778899", 6, 75000.0);
        me1.mostrar();
        me2.mostrar();
        me3.mostrar();
        me4.mostrar();
        me5.mostrar();

        // ===== 5 GERENTES =====
        System.out.println("========== GERENTES ==========");
        Gerente g1 = new Gerente("Roberto Silva", 48, "3001234560", "Manana", 4500000.0);
        Gerente g2 = new Gerente("Patricia Munoz", 43, "3109876540", "Tarde", 4200000.0);
        Gerente g3 = new Gerente("Hernando Cruz", 55, "3205551230", "Noche", 4800000.0);
        Gerente g4 = new Gerente("Gloria Reyes", 39, "3154445560", "Manana", 4300000.0);
        Gerente g5 = new Gerente("Mauricio Ossa", 51, "3007778890", "Tarde", 4600000.0);
        g1.mostrar();
        g2.mostrar();
        g3.mostrar();
        g4.mostrar();
        g5.mostrar();

        // ===== 5 CAJEROS =====
        System.out.println("========== CAJEROS ==========");
        Cajero ca1 = new Cajero("Isabela Cano", 25, "3201112230", 1500000.0, "Manana");
        Cajero ca2 = new Cajero("Tomas Acosta", 32, "3103334450", 2200000.0, "Tarde");
        Cajero ca3 = new Cajero("Lucia Bermudez", 28, "3006667780", 1800000.0, "Noche");
        Cajero ca4 = new Cajero("Esteban Medina", 23, "3159990010", 1350000.0, "Manana");
        Cajero ca5 = new Cajero("Alejandra Rios", 36, "3202223340", 2500000.0, "Tarde");
        ca1.mostrar();
        ca2.mostrar();
        ca3.mostrar();
        ca4.mostrar();
        ca5.mostrar();

        // ===== 5 PLATOS =====
        System.out.println("========== PLATOS ==========");
        Plato p1 = new Plato("Bandeja Paisa", "Plato fuerte", 35000.0, true,
                "Frijoles, arroz, carne, chorizo, chicharron");
        Plato p2 = new Plato("Ajiaco Bogotano", "Sopa", 28000.0, true, "Pollo, papas, maiz, guascas");
        Plato p3 = new Plato("Sancocho de Gallina", "Sopa", 30000.0, false, "Gallina criolla, yuca, platano, papas");
        Plato p4 = new Plato("Cazuela de Mariscos", "Plato fuerte", 45000.0, true,
                "Camarones, calamar, mejillones en salsa");
        Plato p5 = new Plato("Churrasco", "Plato fuerte", 52000.0, true, "Carne de res a la parrilla con guarnicion");
        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
        p4.mostrar();
        p5.mostrar();

        // ===== 5 MESAS =====
        System.out.println("========== MESAS ==========");
        Mesa ms1 = new Mesa(1, 4, true, "Interior", "Ocupada");
        Mesa ms2 = new Mesa(2, 6, false, "Terraza", "Disponible");
        Mesa ms3 = new Mesa(3, 2, true, "Ventana", "Ocupada");
        Mesa ms4 = new Mesa(4, 8, false, "Salon privado", "En limpieza");
        Mesa ms5 = new Mesa(5, 4, false, "Interior", "Disponible");
        ms1.mostrar();
        ms2.mostrar();
        ms3.mostrar();
        ms4.mostrar();
        ms5.mostrar();

        // ===== 5 RESERVAS =====
        System.out.println("========== RESERVAS ==========");
        Reserva r1 = new Reserva("RES001", "Ana Garcia", "2026-05-22", 4, "12:00");
        Reserva r2 = new Reserva("RES002", "Luis Martinez", "2026-05-22", 2, "13:30");
        Reserva r3 = new Reserva("RES003", "Maria Lopez", "2026-05-23", 6, "19:00");
        Reserva r4 = new Reserva("RES004", "Carlos Ruiz", "2026-05-23", 3, "20:30");
        Reserva r5 = new Reserva("RES005", "Sofia Torres", "2026-05-24", 5, "18:00");
        r1.mostrar();
        r2.mostrar();
        r3.mostrar();
        r4.mostrar();
        r5.mostrar();

        System.out.println("==========================================");

    }
}
