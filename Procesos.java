//AbrirPrograma
package FCFS;

// Clase que representa un proceso, solo recibe el tipo de actividad
public class Procesos extends Thread {

    private int tipo; // Tipo de programa o accion
    private String descripcion; // Texto que aparece en la cola

    // Constructor que recibe tipo y descripcion
    public Procesos(int tipo, String descripcion) {
        this.tipo = tipo;
        this.descripcion = descripcion;
    }
    
    //Metodo para obtener la descripcion
    public String getDescripcion() {
        return descripcion;
    }

    // Ejecutar el programa según el tipo
    @Override
    public void run() {
        switch (tipo) {
            case 1:
                Programas.abrirChrome(); //Clase+metodo
                break;
            case 2:
                Programas.abrirCalculadora();//Clase+metodo
                break;
            case 3:
                Programas.TomarCap();//Clase+metodo
                break;
            case 4:
                Programas.PantallaBloqueo();//Clase+metodo
                break;
            default:
                System.out.println("Tipo de proceso no valido.");
        }
    }
}
