package modelo;

import java.sql.*;
import java.util.ArrayList;

/**
 * Clase para automatizar el acceso a los datos de Montes en la BBDD
 */
public class GestorBBDD {

    private final String URL = "jdbc:mysql://10.5.10.26:3306/montes";
    private final String USER = "ikaslea";
    private final String PASS = "Elorrieta00";

    private final String SQL_seleccionar = "Select * from montes";
    private final String SQL_borrar = "Delete from montes";
    private final String SQL_insertar = "Insert into montes values (?,?,?,?,?,?)";

    private Connection conexion;

    // Constructor para abrir y mantener la conexión abierta
    public GestorBBDD() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASS);

        } catch (ClassNotFoundException e) {
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Cerramos la conexión
    public void cerrarConexion() {
        try {
            conexion.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // -----------------------------------------------------------------------

    /**
     * Recuperamos todos los montes de la tabla
     * Leemos de la BBDD y cargamos una lista de montes que devolvemos
     * @return -> ArrayList con todos los montes cargados desde la base de datos
     * @author infkarriaga
     */
    public ArrayList<Monte> getTodosMontes(){
        ArrayList<Monte> lstMontes = new ArrayList<>();

        try {
            Statement stSelect = conexion.createStatement();
            ResultSet rs = stSelect.executeQuery(SQL_seleccionar);
            while (rs.next()) {
                Monte monte = new Monte();

                monte.setNombre( rs.getString("Nombre"));
                monte.setProvincia( rs.getString("Provincia"));
                monte.setAltura(rs.getInt("Altura"));
                monte.setCoordenadas( rs.getString("Coordenadas") );
                monte.setMacizo( rs.getString("Macizo"));
                monte.setRuta(rs.getString("Ruta"));

                lstMontes.add(monte);
            }

            rs.close();
            stSelect.close();

        } catch (SQLException e) {
            System.out.println("Error al cargar la lista de montes desde la BBDD.");
            throw new RuntimeException(e);
        }

        return lstMontes;
    }

    /**
     * Guardamos en la base de datos los montes que tenemos en la lista
     * @param lstMontes -> Lista de montes que insertaremos en la base de datos
     * @author: infkarriaga
     */
    public void guardarMontes(ArrayList<Monte> lstMontes) {

        try {
            // DEBERIAMOS ABRIR UNA TRANSACCIÓN !!!!! PERO AUN NO LO HAN DADO EN BBDD
            // Eliminamos los registros de montes de la bbdd
            Statement stBorrar = conexion.createStatement();
            stBorrar.executeUpdate(SQL_borrar);
            stBorrar.close();

            // INsertamos ahora uno a uno todos los montes que hay en la Lista
            PreparedStatement psInsertar = conexion.prepareStatement( SQL_insertar);
            for( int i = 0; i < lstMontes.size(); i++ ) {
                // Preparo el statement con la INSERT
            	psInsertar.setString(1,lstMontes.get(i).getNombre());
                psInsertar.setString(2,lstMontes.get(i).getProvincia());
                psInsertar.setInt(3,lstMontes.get(i).getAltura());
                psInsertar.setString(4,lstMontes.get(i).getCoordenadas());
                psInsertar.setString(5,lstMontes.get(i).getMacizo());
                psInsertar.setString(6,lstMontes.get(i).getRuta());
                
                // Ejecuto la Inserción
                psInsertar.executeUpdate();
            }

            psInsertar.close();

            // CERRAR LA TRANSACCIÓN
        } catch (SQLException e) {
            System.out.println("Error al INSERTAR en la BASE de DATOS.");
            throw new RuntimeException(e);
        }

    }
}
