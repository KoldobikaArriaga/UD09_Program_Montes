package Controlador;

import Modelo.GestionMontes;
import Modelo.GestorBBDD;
import Modelo.Monte;
import Vista.VistaConsola;


public class AppMontes {

    private static VistaConsola pantalla;
    private static GestionMontes gestionMontes;
    private static GestorBBDD gestorBBDD;

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int aukera = 0;

        pantalla = new VistaConsola();
        gestorBBDD = new GestorBBDD();
        gestionMontes = new GestionMontes();

        do {
            aukera = pantalla.mostrarMenu();

            // Segun la opción hacemos una acción
            switch (aukera) {
                case 1:
                    gestionMontes.setLstMontes(gestionMontes.cargarMontesFichero("/src/Recursos/mendiak.txt"));
                    break;
                case 2:
                    gestionMontes.setLstMontes(gestorBBDD.getTodosMontes());
                    break;
                case 3:
                    anadir_monte();
                    break;
                case 4:
                    gestionMontes.mostrarMontes();
                    break;
                case 5:
                    String buscarMonte = pantalla.leerTexto("Monte a buscar");
                    Monte monteBuscado = gestionMontes.mostrarMonte(buscarMonte);
                    if (monteBuscado != null) {
                        monteBuscado.toString();
                    }
                    break;
                case 6:
                    gestionMontes.eliminarMonte(pantalla.leerTexto("Monte a eliminar"));
                    break;
                case 7:
                    gestorBBDD.guardarMontes();
                    break;
                default:
                    break;
            }
        } while (aukera != 0);
    }

    /**
     *
     */
    private static void anadir_monte() {
        Monte mendia = new Monte();

        // Falta la validación
        mendia.setNombre(pantalla.leerTexto("Nombre del monte"));
        mendia.setProvincia(pantalla.leerTexto("Provincia"));
        mendia.setAltura(pantalla.leerNumero("Altura del monte"));
        mendia.setCoordenadas(pantalla.leerTexto("Coordenadas del monte"));
        mendia.setMacizo(pantalla.leerTexto("Macizo del monte"));
        mendia.setRuta(pantalla.leerTexto("Ruta del monte"));

        gestionMontes.gehituMendia(mendia);
    }
}
