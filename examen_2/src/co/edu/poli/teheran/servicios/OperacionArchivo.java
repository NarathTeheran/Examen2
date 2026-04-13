package co.edu.poli.teheran.servicios;

import co.edu.poli.teheran.modelo.Obradearte;

public interface OperacionArchivo {
	public String serializar(Obradearte[] obras, String path, String name);
	public Obradearte[] deserializar(String path, String name);
}
