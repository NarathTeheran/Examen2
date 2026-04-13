package co.edu.poli.teheran.modelo;

import java.io.Serializable;

public class Pintura extends Obradearte implements Serializable{
	private String tecnica;

	public Pintura(String codigo, String titulo, String fechadecreacion, double altura, double ancho, Artista artista,
			String tecnica) {
		super(codigo, titulo, fechadecreacion, altura, ancho, artista);
		this.tecnica = tecnica;
	}

	public String getTecnica() {
		return tecnica;
	}

	public void setTecnica(String tecnica) {
		this.tecnica = tecnica;
	}

	@Override
	public String toString() {
        return "Pintura{" +
        		"tecnica= " + tecnica +
        		", base= " + super.toString() +
                '}';
    }
	
}
