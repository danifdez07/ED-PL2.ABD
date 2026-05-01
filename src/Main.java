import java.util.Scanner;
import java.io.*;
public class Main {
    static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
        boolean programaEncendido = true;


        while (programaEncendido) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("¿Qué árbol quieres usar?");
            System.out.println("1. Familia");
            System.out.println("2. Paises");
            System.out.println("3. Salir del programa");

            int opcion = teclado.nextInt();
            teclado.nextLine();

            Nodo<String> Seleccion = null;
            String archivoUsado = "";

            if (opcion == 1) {
                archivoUsado = "familia.dat";
                Seleccion = cargar(archivoUsado);
                if (Seleccion == null) {
                    Seleccion = ArbolFamilia.crear();
                }
            } else if (opcion == 2) {
                archivoUsado = "paises.dat";
                Seleccion = cargar(archivoUsado);
                if (Seleccion == null) {
                    Seleccion=ArbolPaises.crear();
                }
            } else if (opcion == 3) {
                programaEncendido = false;
                System.out.println("¡Hasta pronto!");
                continue;
            } else {
                System.out.println("Opción no válida.");
                continue;
            }

            boolean seguirJugando = true;
            while (seguirJugando) {
                jugar(Seleccion);

                guardar(Seleccion, archivoUsado);
                System.out.println("¿Quieres echar otra partida a este mismo juego? (si/no)");
                String r = teclado.nextLine();
                if (r.equalsIgnoreCase("no")) {
                    seguirJugando = false;
                }
            }
        }
    }
    public static void jugar(Nodo<String> nodoActual) {
        if(nodoActual.getNodoIzquierda()!= null || nodoActual.getNodoDerecha()!=null){
            System.out.println(nodoActual.getDato() + " (escribe si o no)");
            String respuesta = teclado.nextLine();
            if(respuesta.equalsIgnoreCase("si")){
                jugar(nodoActual.getNodoIzquierda());
            }
            else {jugar(nodoActual.getNodoDerecha());}
        }
        else{
            System.out.println("creo que estas pensando en " + nodoActual.getDato());
            System.out.println("¿He acertado? (si/no)");
            String acierto = teclado.nextLine();
            if(acierto.equalsIgnoreCase("si")){
                System.out.println("GENIAL");
            }
            else{System.out.println("Vaya... pues nada ¿En quien pensabas?");
                String respuestacorrecta = teclado.nextLine();
                System.out.println("Escribe una pregunta que sea verdadera para " + respuestacorrecta + " pero falsa para " + nodoActual.getDato());
                String nuevaPregunta = teclado.nextLine();
                String DatoAntiguo = nodoActual.getDato();
                nodoActual.setDato(nuevaPregunta);
                Nodo<String> nodoNuevo = new Nodo<>  (respuestacorrecta);
                Nodo<String> nodoAntiguo = new Nodo<>  (DatoAntiguo);
                nodoActual.setNodoIzquierda(nodoNuevo);
                nodoActual.setNodoDerecha(nodoAntiguo);
                System.out.println("Perfecto!! aprendi algo nuevo");}
        }
    }
    public static void guardar(Nodo<String> raiz, String nombreArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(raiz);
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static Nodo<String> cargar(String nombreArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            return (Nodo<String>) ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}
