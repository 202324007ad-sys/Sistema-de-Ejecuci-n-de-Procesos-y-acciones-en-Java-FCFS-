//Abrir Programa
package FCFS;

import java.io.IOException; //Para manejar excepciones
// Clase con métodos para abrir programas 
public class Programas {

    public static void abrirChrome() {
        try {
            //Direccion para abrir Chrome
            new ProcessBuilder("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe").start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void abrirCalculadora() {
        try {
            //Direccion para abrir calculadora
            new ProcessBuilder("calc.exe").start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void TomarCap() {
        try {
            //Comando para tomar captura
            new ProcessBuilder("explorer.exe", "ms-screenclip:").start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void PantallaBloqueo() {
        try {
            //Comado para Bloquear pantalla
            new ProcessBuilder("rundll32.exe", "user32.dll,LockWorkStation").start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
