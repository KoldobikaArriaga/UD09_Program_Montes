package modelo;

import java.util.Objects;

public class Monte {

	private String nombre;
	private String provincia;
	private int altura;
	private String coordenadas;
	private String macizo;
	private String ruta;
	
	// CONSTRUCTORES
	public Monte() {
		super();
	}
	
	public Monte(String nombre, String provincia, int altura, String coordenadas, String macizo, String ruta) {
		this.nombre = nombre;
		this.provincia = provincia;
		this.altura = altura;
		this.coordenadas = coordenadas;
		this.macizo = macizo;
		this.ruta = ruta;
	}

	// Getters y Setters ---------------------------------------------------
	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the provincia
	 */
	public String getProvincia() {
		return provincia;
	}

	/**
	 * @param provincia the provincia to set
	 */
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	/**
	 * @return the altura
	 */
	public int getAltura() {
		return altura;
	}

	/**
	 * @param altura the altura to set
	 */
	public void setAltura(int altura) {
		this.altura = altura;
	}

	/**
	 * @return the coordenadas
	 */
	public String getCoordenadas() {
		return coordenadas;
	}

	/**
	 * @param coordenadas the coordenadas to set
	 */
	public void setCoordenadas(String coordenadas) {
		this.coordenadas = coordenadas;
	}

	/**
	 * @return the macizo
	 */
	public String getMacizo() {
		return macizo;
	}

	/**
	 * @param macizo the macizo to set
	 */
	public void setMacizo(String macizo) {
		this.macizo = macizo;
	}

	/**
	 * @return the ruta
	 */
	public String getRuta() {
		return ruta;
	}

	/**
	 * @param ruta the ruta to set
	 */
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	@Override
	public String toString() {
		return "Monte [nombre=" + nombre + ", provincia=" + provincia + ", altura=" + altura + ", coordenadas="
				+ coordenadas + ", macizo=" + macizo + ", ruta=" + ruta + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(altura, coordenadas, macizo, nombre, provincia, ruta);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Monte other = (Monte) obj;
		return altura == other.altura && Objects.equals(coordenadas, other.coordenadas)
				&& Objects.equals(macizo, other.macizo) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(provincia, other.provincia) && Objects.equals(ruta, other.ruta);
	}


	

	

	
}
