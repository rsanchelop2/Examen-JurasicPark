package es.masanz.ut7.jurasicpark.app;

import es.masanz.ut7.jurasicpark.model.Parque;

import java.util.Scanner;

public class ParqueApp {

    private static Parque parque = new Parque();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        while (opcion != 9) {
            mostrarMenu();
            opcion = 0;
            try{
                opcion = scanner.nextInt();
            } catch (Exception e) {

            }
            scanner.nextLine(); 
            switch (opcion) {
                case 1:
                    poblarParque();
                    break;
                case 2:
                    listarDinosauriosPorNombre();
                    break;
                case 3:
                    listarDinosauriosPorEspecie();
                    break;
                case 4:
                    listarDinosauriosPorVelocidad();
                    break;
                case 5:
                    simularDia();
                    break;
                case 6:
                    repoblarParque();
                    break;
                case 9:
                    salir();
                    break;
                default:
                    opcionInvalida();
            }
        };
    }

    private static void listarDinosauriosPorVelocidad() {
        parque.listarDinosauriosPorVelocidad();
    }

    private static void listarDinosauriosPorEspecie() {
        parque.listarDinosauriosPorEspecie();
    }

    private static void opcionInvalida() {
        System.out.println("Opción no valida.");
    }

    private static void salir() {
        System.out.println("Saliendo de la aplicacion.");
    }

    private static void simularDia() {
        parque.simularDia();
    }

    private static void listarDinosauriosPorNombre() {
        parque.listarDinosauriosPorNombre();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Menú Jurassic Park ---");
        System.out.println("1. Poblar Parque");
        System.out.println("2. Listar dinosaurios por nombre");
        System.out.println("3. Listar dinosaurios por especie");
        System.out.println("4. Listar dinosaurios por velocidad");
        System.out.println("5. Simular un día");
        System.out.println("6. Repoblar parque");
        System.out.println("9. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void poblarParque(){
        parque.repoblarParque(10);
    }

    private static void repoblarParque() {
        System.out.print("¿Cuántos dinosaurios quieres crear?: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();
        parque.repoblarParque(cantidad);
    }
}
