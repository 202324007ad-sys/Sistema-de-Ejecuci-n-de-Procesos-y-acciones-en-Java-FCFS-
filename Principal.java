//AbrirPrograma
package FCFS;

import java.util.ArrayList;//Libreria para crear una lista
import java.util.Scanner; //Libreria para recibir datos desde teclado

public class Principal {

    static ArrayList<Procesos> listaProcesos = new ArrayList<>(); //Crear lista

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Objeto para recibir datos desde teclado
        int opc; //Variable para almacenar la opcion del usuario

        //Se empleó do-while para que el menu se muestre mientras la opcion no sea salir
        do {
            //Menu de opciones
            System.out.println("--- MENU PRINCIPAL ---");
            System.out.println("1. Crear proceso");
            System.out.println("2. Mostrar cola");
            System.out.println("3. Ejecutar procesos");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            opc = sc.nextInt(); //Guardar opcion
            sc.nextLine(); //Limpiar buffer-> Cajita para que no surgan errores por el enter 

            switch (opc) {
                case 1:
                    crearProceso(sc);
                    break;
                case 2:
                    mostrarCola();
                    break;
                case 3:
                    ejecutarProcesos();
                    break;
                case 4:
                    System.out.println("Bye :)");
                    break;
                default:
                    System.out.println("Error Intentalo de nuevo");
            }
        } while (opc != 4);
    }

    // Crear proceso y agregarlo a la cola
    //Se pasa sc porque fue el objeto creado para recibir datos
    public static void crearProceso(Scanner sc) { 
        System.out.println("------- PROGRAMAS Y ACCIONES DISPONIBLES ---");
        System.out.println("1. Google Chrome");
        System.out.println("2. Calculadora");
        System.out.println("3. Tomar Captura de pantalla");
        System.out.println("4. Bloquear la pantalla");
        System.out.print("Selecciona el programa: ");
        int tipo = sc.nextInt();
        sc.nextLine(); //Limpiar el buffer para evitar que el enter cause inconvenientes
        String descripcion = ""; //Aqui se pondra la descripcion para saber que proceso va en la cola

        switch (tipo) {
            case 1:
                descripcion = "Abrir Google Chrome";
                break;
            case 2:
                descripcion = "Abrir Calculadora";
                break;
            case 3:
                descripcion = "Tomar Captura de pantalla";
                break;
            case 4:
                descripcion = "Bloquear la pantalla";
                break;
            default:
                System.out.println("Opcion no valida");
                return;
        }

        //Crear proceso con su descripcion personalizada LISTA
        Procesos p = new Procesos(tipo, descripcion); // Objeto de la clase procesos
        listaProcesos.add(p);
        System.out.println("Proceso agregado a la cola: " + descripcion);
    }

    // Mostrar la cola de procesos
    public static void mostrarCola() {
        if (listaProcesos.isEmpty()) { //Si esta vacia
            System.out.println("No hay procesos en la cola.");
        } else {
            System.out.println("--- COLA DE PROGRAMAS Y ACCIONES ---");
            int contador = 1; //Variable para numerar los procesos
            for (Procesos p : listaProcesos) {
                System.out.println(contador + ". " + p.getDescripcion());
                contador++;
            }
        }
    }

    // Ejecutar todos los procesos en orden (uno por uno)
    public static void ejecutarProcesos() {
        if (listaProcesos.isEmpty()) {
            System.out.println("No hay programas para ejecutar.");
        } else {
            System.out.println("--- EJECUTANDO PROGRAMAS Y ACCIONES ---");
            for (Procesos p : listaProcesos) { //Para cada proceso 'p' de la lista
                p.start();
                try {
                    p.join(); // Esperar a que termine antes del siguiente
                    Thread.sleep(3000); // Espera 3 segundo entre programas
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            listaProcesos.clear(); // Vaciar la cola después
            System.out.println("Todos los programas se han ejecutado.");
        }
    }
}
