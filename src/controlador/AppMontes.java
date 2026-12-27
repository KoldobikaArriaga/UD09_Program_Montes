package controlador;

// Como estamos en MVC, vamos a importar las clases que tenemos para el Modelo y la Vista, aqui en el Controlador.
import modelo.GestionMontes;
import modelo.GestorBBDD;
import modelo.Monte;
import vista.VistaConsola;


public class AppMontes {

    private static VistaConsola pantalla;
    private static GestionMontes gestionMontes;
    private static GestorBBDD gestorBBDD;

    public static void main(String[] args) {
        // Variables y objetos principales de la aplicación
        int aukera = 0;

        pantalla = new VistaConsola();
        gestorBBDD = new GestorBBDD();
        gestionMontes = new GestionMontes();

        do {
            aukera = pantalla.mostrarMenu();

            // Segun la opción hacemos una acción
            switch (aukera) {
                case 1:
                    // Cargamos el fichero de mendiak.txt, utilizando el objeto sobre la Lista.
                    // Inicializamos la lista con el SETter y la lista que nos devuelve la carga de montes.
                    gestionMontes.setLstMontes(gestionMontes.cargarMontesFichero("src/Recursos/mendiak.txt"));
                    break;
                case 2:
                    gestionMontes.setLstMontes(gestorBBDD.getTodosMontes());
                    break;
                case 3:
                    anadir_monte();
                    break;
                case 4:
                    System.out.println(gestionMontes.mostrarMontes());
                    break;
                case 5:
                    bilatuMonte();
                    break;
                case 6:
                    ezabatuMonte();
                    break;
                case 7:
                    gordeMontes();
                    break;
                case 0:
                    System.out.println("Eskerrik asko! Hurrengorarte.");
                    break;
                default:
                    System.out.println("Opción no permitida");
                    break;
            }
        } while (aukera != 0);

        // Nunca olvidar el cerrar la conexión de la base de datos, que hemos abierto al crear este objeto.
        gestorBBDD.cerrarConexion();
    }

    /**
     * Se guardan todos los montes que hay en Gestión de Montes, en la BBDD
     */
    private static void gordeMontes() {

        gestorBBDD.guardarMontes(gestionMontes.getLstMontes());
        System.out.println("Montes almacenados en el BBDD.\n");
    }

    /**
     * Eliminamos un monte, cuyo nombre nos lo da el usuario
     * Damos un mensaje en función de si se elimina o no.
     *
     * @author infkarriaga
     */
    private static void ezabatuMonte() {

        if (gestionMontes.eliminarMonte( pantalla.leerTexto("Monte a eliminar"))) {
            System.out.println("Monte eliminado");
        } else {
            System.out.println("Monte no eliminado");
        }
    }

    /**
     *
     */
    private static void bilatuMonte() {
        String buscarMonte = pantalla.leerTexto("Monte a buscar");

        Monte monteBuscado = gestionMontes.mostrarMonte(buscarMonte);

        if (monteBuscado != null) {
            System.out.println(monteBuscado.toString());
        } else {
            System.out.println("Monte a buscar no existe");
        }
        System.out.println();
    }

    /**
     * Función para preguntar por los datos e incluirlos en un objeto Monte
     */
    private static void anadir_monte() {
        Monte mendia = new Monte();

        // Pedimos por pantalla los campos y los metemos en el monte "mendia".
        String nuevoNombre = pantalla.leerTextoRestriccion("Nombre del monte", 50); 
        mendia.setNombre( nuevoNombre);
        
        mendia.setProvincia(
        		pantalla.leerTextoRestriccion("Provincia", 50));
        mendia.setAltura(
        		pantalla.leerNumeroRestriccion("Altura del monte", 100, 2000));
        mendia.setCoordenadas(
        		pantalla.leerTextoRestriccion("Coordenadas del monte", 50));
        mendia.setMacizo(
        		pantalla.leerTextoRestriccion("Macizo del monte", 50));
        mendia.setRuta(
        		pantalla.leerTextoRestriccion("Ruta del monte", 150));

        gestionMontes.gehituMendia(mendia);
    }
}
