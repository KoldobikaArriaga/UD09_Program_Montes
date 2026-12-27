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
                    // Podríamos haberlo hecho en un único paso, si el método cargarMontesFichero() ya asignara el objeto Lista en la clase, sin necesidad de hacer el SETter.
                    gestionMontes.setLstMontes(gestionMontes.cargarMontesFichero("src/Recursos/mendiak.txt"));
                    break;
                case 2:
                    // Llamamos a la base de datos para hacer la Select de todos los montes y crear una lista de montes
                    // y ese resultado lo asignamos al objeto de gestión usando el SETter.
                    gestionMontes.setLstMontes(gestorBBDD.getTodosMontes());
                    break;
                case 3:
                    // Añadir un nuevo monte
                    anadir_monte();
                    break;
                case 4:
                    // Imprimir todos los montes, usando el método del objeto de Gestión de Montes.
                    System.out.println(gestionMontes.mostrarMontes());
                    break;
                case 5:
                    // Buscamos un monte
                    bilatuMonte();
                    break;
                case 6:
                    // Borramos un monte
                    ezabatuMonte();
                    break;
                case 7:
                    // Guardamos un monte en la Base de Datos
                    gordeMontes();
                    break;
                case 0:
                    // Salimos
                    System.out.println("Eskerrik asko! Hurrengorarte.");
                    break;
                default:
                    // Es muy torpe, se ha equivocado de opción.
                    System.out.println("Opción no permitida");
                    break;
            }
        } while (aukera != 0);

        // Nunca olvidar el cerrar la conexión de la base de datos, que hemos abierto al crear este objeto.
        // Y cerramos el objeto pantalla para cerrar el Scanner.
        // Ambos métodos nos los hemos inventado nosotros para que no quede nada abierto.
        gestorBBDD.cerrarConexion();
        pantalla.cerrar();
    }

    /**
     * Se guardan todos los montes que hay en Gestión de Montes, en la BBDD.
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
            System.out.println("Monte eliminado.");
        } else {
            System.out.println("Monte no eliminado o no encontrado.");
        }
    }

    /**
     * Buacamos un monte cuyo nombre pedimos por teclado usando la clase vista de Pantalla.
     * mostrarMonte lo busca y devuelve un objeto Monte si lo ha encontrado.
     * Si lo ha encontrado, entonces lo imprime en pantalla con su método toString
     * Si no lo ha encontrado, da el mensaje de que no existe.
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
     * Función para preguntar por los datos e incluirlos en un objeto Monte.
     * Creamos el objeto Monte vacio y lo rellenamos con los SETters y los valores leidos por teclado desde la Pantalla.
     * Finalmente incluido en la GestionMontes, en la Lista de Montes, este Monte creado.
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
