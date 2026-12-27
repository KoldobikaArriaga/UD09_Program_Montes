package modelo;

import java.io.*;
import java.util.ArrayList;

//import static java.lang.String.format;

/*
    Esta clase lleva la gestión de la Lista de Montes.
    También he incluido las funciones relacionadas con la lecturas de los montes desde el fichero mendiak.txt

    Utilizo formatos que he definido como constantes para dar el mismo aspecto a los listados que se imprimen
*/

public class GestionMontes {

    public final String FORMATO_CABECERA = "%-50s | %-50s | %-6s | %-50s | %-50s\n" + "------------------------------------------------------------------\n";
    public final String FORMATO_LINEA = "%-50s | %-50s | %6d | %-50s | %-50s \nRuta: %-150s\n";

    private final String SEPARADOR = ":";
    private final String SEPARADOR_REGISTRO = "----------------";

    private ArrayList<Monte> lstMontes;

    // Constructor
    public GestionMontes() {
        this.lstMontes = new ArrayList<>();
    }

    /**
     * Añadir monte
     *
     * @param mendiBerria objeto Monte a añadir a la lista de montes
     * @return boolean. True si se ha añadido correctamente , False si no se ha añadido correctamente
     * @author: infkarriaga
     */
    public boolean gehituMendia(Monte mendiBerria) {
        return lstMontes.add(mendiBerria);
    }

    /**
     * Mostrar montes
     *
     * @return una cadena de texto con los montes a mostrar
     * @author infkarriaga
     */
    public String mostrarMontes() {
        // vamos a contruir una lista montes con cabecera etc
        String listaMontes = "";

        listaMontes = String.format(FORMATO_CABECERA,
                "Nombre",
                "Territorio Histórico",
                "Altura",
                "Coordenadas",
                "Macizo");

        // Ahora recorremos la lista e imprimimos cada elemento
        for (int i = 0; i < lstMontes.size(); i++) {
            Monte mendia = lstMontes.get(i);

            listaMontes = listaMontes.concat(String.format(FORMATO_LINEA,
                    mendia.getNombre(),
                    mendia.getProvincia(),
                    mendia.getAltura(),
                    mendia.getCoordenadas(),
                    mendia.getMacizo(),
                    mendia.getRuta()));
        }

        return listaMontes;
    }

    /**
     * Mostrar monte por nombre
     *
     * @param nombre
     * @return Monte si se ha encontrado un monte con ese nombre. Null si no se ha encontrado.
     * @author infkarraiga
     */
    public Monte mostrarMonte(String nombre) {
        boolean bEncontrado = false;
        boolean bNoExiste = false;
        Monte monteBuscado = null;

        while (!bEncontrado && !bNoExiste) {
            for (int i = 0; i < lstMontes.size(); i++) {
                Monte mendia = lstMontes.get(i);
                if (nombre.equals(mendia.getNombre())) {
                    bEncontrado = true;
                    monteBuscado = mendia;
                }
            }

            // Si salgo del bucle y no lo he encontrado entonces No Existe.
            if (!bEncontrado) {
                bNoExiste = true;
            }
        }

        return monteBuscado;
    }

    // Eliminar monte

    /**
     * Eliminar un monte de la lista, utilizando su nombre.
     *
     * @param nombre String con el nombre del monte a eliminar
     * @return boolean -> true si se ha podido borrar, false si no se ha podido borrar
     * @author infkarriaga
     */
    public boolean eliminarMonte(String nombre) {
        boolean bEliminado = false;

        // Recorro la lista, si lo encuentro lo borro y envío un true.
        for (int i = 0; i < lstMontes.size(); i++) {
            Monte mendia = lstMontes.get(i);

            if (nombre.equals(mendia.getNombre())) {
                lstMontes.remove(i);
                bEliminado = true;
            }
        }

        return bEliminado;
    }


    //

    /**
     * Caraga la lista de montes desde el Fichero, pero elimina toda la lista de Montes (usado antes de cargar la lista desde BBDD o fichero
     * y despues los carga.
     *
     * @return ArrayList<Monte> lista de montes vacia y lista para ser cargada
     * @author infkarriaga
     */
    public ArrayList<Monte> cargarMontesFichero(String ruta) {
        String linea = "";
        String tempNombre="", tempProvincia="", tempCoordenadas="", tempMacizo="", tempRuta="";
        int tempAltura=0;

        File fMontes = new File(ruta);
        FileReader frMontes = null;
        try {
            frMontes = new FileReader(fMontes);
            BufferedReader brMontes = new BufferedReader(frMontes);

            // Vacio la lista, porque voy a cargarla toda de nuevo desde el fichero
            if(lstMontes != null){
                lstMontes.clear();
            }

            while ((linea = brMontes.readLine()) != null) {

                String[] lineaMonte = linea.split(SEPARADOR);

                switch (lineaMonte[0]) {
                    case "Nombre":
                        tempNombre = lineaMonte[1];
                        break;
                    case "Provincia":
                        tempProvincia = lineaMonte[1];
                        break;
                    case "Altura":
                        tempAltura = Integer.parseInt(lineaMonte[1]);
                        break;
                    case "Coordenadas":
                        tempCoordenadas = lineaMonte[1];
                        break;
                    case "Macizo":
                        tempMacizo = lineaMonte[1];
                        break;
                    case "RutaHabitual":
                        tempRuta = lineaMonte[1];
                        break;
                    case SEPARADOR_REGISTRO:
                        lstMontes.add( new Monte(tempNombre, tempProvincia, tempAltura, tempCoordenadas, tempMacizo, tempRuta));
                        break;
                } // switch
            } // while

            // Cierro ficheros
            brMontes.close();
            frMontes.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: Fichero no encontrado: " + ruta);
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.out.println("Error: Fichero no encontrado: " + ruta);
            throw new RuntimeException(e);
        }

        // Devuelvo la nueva lista de montes cargada desde el fichero de texto.
        return lstMontes;
    }

    // GETters y SETters de la Lista de Montes ---------------------------------
    
    /**
     * @return devuelvo el objeto con el ArrayList que tiene la lista de montes: lstMontes
     */
    public ArrayList<Monte> getLstMontes() {
        return lstMontes;
    }

    /**
     * @param lstMontes es la lista de montes ha hacer set
     */
    public void setLstMontes(ArrayList<Monte> lstMontes) {
        this.lstMontes = lstMontes;
    }

}
