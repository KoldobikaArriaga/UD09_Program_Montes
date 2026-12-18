package Modelo;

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
    private final String SQL_insertar = "Insert into montes values (?,?,?,?,?,?)";

    private Connection conexion;

    // Constructor para mantener la conexión abierta
    public GestorBBDD() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASS);

        } catch (ClassNotFoundException e) {
        }
    }

    // Cerramos la conexión
    public void cerrarConexion() {
        conexion.close();
    }

    // Recuperamos todos los montes de la tabla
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

}
