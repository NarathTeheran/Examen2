package co.edu.poli.teheran.modelo;
import java.io.Serializable;

public class Obradearte implements Serializable{
	private String codigo;
	private String titulo;
	private String fechadecreacion;
	private double altura;
	private double ancho;
	private Artista artista;
	
	public Obradearte(String codigo, String titulo, String fechadecreacion, double altura, double ancho,
			Artista artista){
		super();
		this.codigo = codigo;
		this.titulo = titulo;
		this.fechadecreacion = fechadecreacion;
		this.altura = altura;
		this.ancho = ancho;
		this.artista = artista;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getFechadecreacion() {
		return fechadecreacion;
	}

	public void setFechadecreacion(String fechadecreacion) {
		this.fechadecreacion = fechadecreacion;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public double getAncho() {
		return ancho;
	}

	public void setAncho(double ancho) {
		this.ancho = ancho;
	}

	public Artista getArtista() {
		return artista;
	}

	public void setArtista(Artista artista) {
		this.artista = artista;
	}

	@Override
	public String toString() {
		return "Obradearte [codigo=" + codigo + ", titulo=" + titulo + ", fechadecreacion=" + fechadecreacion
				+ ", altura=" + altura + ", ancho=" + ancho + ", artista=" + artista + "]";
	}

}
