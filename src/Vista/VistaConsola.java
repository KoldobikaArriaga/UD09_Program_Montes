package Vista;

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

    public String leerTexto(String nombreCampo) {
        String texto;
        System.out.print(nombreCampo + ": ");

        texto = teklado.nextLine();

        return texto;
    }

    public int leerNumero(String nombreCampo) {
        int numero;
        System.out.print(nombreCampo + ": ");
        numero = Integer.parseInt(teklado.nextLine());

        return numero;
    }
}
