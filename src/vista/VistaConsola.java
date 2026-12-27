package vista;

import java.util.Scanner;

public class VistaConsola {

    private Scanner teklado = null;

    public VistaConsola() {
        teklado = new Scanner(System.in);
    }

    public void cerrar() {
        teklado.close();
    }

    /**
     * Función para mostrar el mennu principal de la aplicación de montes
     *
     * @author: infkarriaga
     */
    public int mostrarMenu() {
        int aukera;

        System.out.println("MENU PRINCIPAL");
        System.out.println("------------------------------------");
        System.out.println("""
                1.- Cargar montes (txt)
                2.- Cargar montes (bd)
                3.- Añadir monte
                4.- Mostrar montes
                5.- Mostrar monte por nombre
                6.- Eliminar monte.
                7.- Guardar montes (bd)
                0.- Fin
                ------------------------------------
                """);
        System.out.print("Seleccione opción: ");
        aukera = Integer.parseInt(teklado.nextLine());

        return aukera;
    }

    /**
     * Pregunta genérica de un dato de tipo texto.
     * @param nombreCampo -> nombre del dato por el que se pregunta
     * @return -> texto devuelto.
     * @author: infkarriaga
     */
    public String leerTexto(String nombreCampo) {
        String texto;
        System.out.print(nombreCampo + ": ");

        texto = teklado.nextLine();

        return texto;
    }

    /**
     * @param nombreCampo -> nombre del campo a preguntar
     * @param maxCaracteres ->limite maximo de caracteres a utilizar
     * @return String con la cadena con los límites validados
     * @author: infkarriaga
     */
    public String leerTextoRestriccion( String nombreCampo, int maxCaracteres){
        String texto;

        texto = leerTexto(nombreCampo);
        if( texto.length() >= maxCaracteres) {
        	texto = texto.substring(0, maxCaracteres);	
        }

        return texto;
    }

    /**
     * Leer un numero desde teclado, utilizando el nombreCampo como texto para la pregunta.
     * @param nombreCampo
     * @return
     * @author: infkarriaga
     */
    public int leerNumero(String nombreCampo) {
        int numero;
        System.out.print(nombreCampo + ": ");
        numero = Integer.parseInt(teklado.nextLine());

        return numero;
    }

    public int leerNumeroRestriccion(String nombreCampo, int min, int max){
        int numero;
        do {
            System.out.print("El numero debe estar entre " + min + " y " + max);
            numero = leerNumero(nombreCampo);
        }while (numero <= min || numero >= max);

        return numero;
    }


}
