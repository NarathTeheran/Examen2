package co.edu.poli.teheran.modelo;

import java.io.Serializable;

public class Escultura extends Obradearte implements Serializable {
	private String material;

	public Escultura(String codigo, String titulo, String fechadecreacion, double altura, double ancho, Artista artista,
			String material) {
		super(codigo, titulo, fechadecreacion, altura, ancho, artista);
		this.material = material;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	@Override
	public String toString() {
		return "Escultura{" +
				"material= " + material +
        		", base= " + super.toString() +
                '}';	}
	
}
