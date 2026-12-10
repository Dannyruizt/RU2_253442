import java.util.Scanner;

public class SistemaVeterinariaMovil {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ColaVeterinaria cola = new ColaVeterinaria();
        int opcion = 0;

        do {
            mostrarMenu(cola);
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[Error] Ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    registrarNuevaMascota(scanner, cola);
                    break;
                case 2:
                    cargarDatosPrueba(cola);
                    break;
                case 3:
                    asignarTurnos(cola);
                    break;
                case 4:
                    mostrarCola(cola);
                    break;
                case 5:
                    atenderMascota(cola);
                    break;
                case 6:
                    System.out.println("\nFinalizando sistema de la unidad móvil...");
                    break;
                default:
                    System.out.println("\n[Error] Opción fuera de rango.");
            }
        } while (opcion != 6);

        scanner.close();
    }

    private static void mostrarMenu(ColaVeterinaria cola) {
        System.out.println("\n=======================================================");
        System.out.println("  UNIDAD MÓVIL VETERINARIA - CONTROL DE TURNOS (FIFO)");
        System.out.println("  Cupo ocupado: " + cola.getCantidad() + "/" + ColaVeterinaria.CAPACIDAD_MAXIMA);
        System.out.println("=======================================================");
        System.out.println("1. Registrar ingreso de mascota");
        System.out.println("2. Cargar registros de prueba hasta completar los 10 cupos");
        System.out.println("3. Asignar y registrar turnos (requiere 10 mascotas)");
        System.out.println("4. Mostrar mascotas en cola");
        System.out.println("5. Atender siguiente mascota (Desencolar)");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void registrarNuevaMascota(Scanner scanner, ColaVeterinaria cola) {
        if (cola.estaLlena()) {
            System.out.println("\n[Cupo Lleno] La unidad móvil alcanzó el límite de 10 mascotas por jornada.");
            return;
        }
        System.out.print("Nombre de la mascota: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Especie (Perro, Gato, etc.): ");
        String especie = scanner.nextLine().trim();
        System.out.print("Nombre del propietario: ");
        String propietario = scanner.nextLine().trim();

        Mascota nueva = new Mascota(nombre, especie, propietario);
        if (cola.registrarMascota(nueva)) {
            System.out.println(">> Mascota '" + nombre + "' ingresada en posición #" + cola.getCantidad());
            if (cola.estaLlena()) {
                System.out.println(">> ¡Cupo de 10 mascotas completado! Proceda a registrar los turnos (Opción 3).");
            }
        }
    }

    private static void cargarDatosPrueba(ColaVeterinaria cola) {
        if (cola.estaLlena()) {
            System.out.println("\n[Aviso] La cola ya tiene los 10 pacientes registrados.");
            return;
        }
        String[][] datosPrueba = {
            {"Max", "Perro", "Carlos Ruiz"},
            {"Luna", "Gato", "Ana Gómez"},
            {"Rocky", "Perro", "Luis Pérez"},
            {"Mía", "Gato", "Sofía Torres"},
            {"Toby", "Perro", "Jorge Díaz"},
            {"Nala", "Gato", "Elena Castro"},
            {"Bruno", "Perro", "Mario Vargas"},
            {"Coco", "Ave", "Lucía Méndez"},
            {"Simba", "Gato", "Pedro Rojas"},
            {"Kira", "Perro", "Valeria Soto"}
        };
        int indice = 0;
        while (!cola.estaLlena() && indice < datosPrueba.length) {
            Mascota m = new Mascota(
                datosPrueba[indice][0],
                datosPrueba[indice][1],
                datosPrueba[indice][2]
            );
            cola.registrarMascota(m);
            indice++;
        }
        System.out.println("\n>> Se completó el registro diario de 10 mascotas en orden de llegada.");
        asignarTurnos(cola);
    }

    private static void asignarTurnos(ColaVeterinaria cola) {
        if (!cola.registrarTurnosDiarios()) {
            System.out.println("\n[Aviso] Aún no se completa el registro de los "
                    + ColaVeterinaria.CAPACIDAD_MAXIMA + " pacientes diarios. Registrados actualmente: "
                    + cola.getCantidad());
            return;
        }
        System.out.println("\n>>> Turnos registrados exitosamente para los 10 pacientes en orden de llegada.");
        mostrarCola(cola);
    }

    private static void mostrarCola(ColaVeterinaria cola) {
        if (cola.estaVacia()) {
            System.out.println("\nLa cola de atención está vacía.");
            return;
        }
        System.out.println("\n--- LISTA DE PACIENTES EN COLA (Orden de llegada) ---");
        Mascota[] mascotas = cola.obtenerMascotasEnCola();
        for (int i = 0; i < mascotas.length; i++) {
            System.out.println((i + 1) + ". " + mascotas[i]);
        }
        System.out.println("-----------------------------------------------------");
    }

    private static void atenderMascota(ColaVeterinaria cola) {
        if (!cola.isTurnosAsignados() && !cola.estaVacia()) {
            System.out.println("\n[Aviso] Primero complete los 10 registros y asigne los turnos (Opción 3).");
            return;
        }
        Mascota siguiente = cola.atenderSiguiente();
        if (siguiente == null) {
            System.out.println("\nNo hay mascotas pendientes por atender.");
        } else {
            System.out.println("\n>>> ATENDIENDO AHORA: " + siguiente);
        }
    }
}
