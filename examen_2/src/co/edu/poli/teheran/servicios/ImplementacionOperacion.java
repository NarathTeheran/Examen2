package co.edu.poli.teheran.servicios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import co.edu.poli.teheran.modelo.Obradearte;

public class ImplementacionOperacion {
	private Obradearte[] arregloObra;

	public ImplementacionOperacion() {
    	arregloObra = new Obradearte[2]; 
	}

	public Obradearte[] getArregloObra() {
		return arregloObra;
	}

	public void setArregloObra(Obradearte[] arregloObra) {
		this.arregloObra = arregloObra;
	}

	 public String crear(Obradearte obra) {
	        if (obra == null) {
	            return "La obra es null";
	        }
	        if (obra.getCodigo() == null || obra.getCodigo().isEmpty()) {
	            return "El codigo de la obra no es valido";
	        }
	        for (Obradearte s : arregloObra) {
	            if (s != null && s.getCodigo().equals(obra.getCodigo())) {
	                return "Error: Ya existe una obra con ese codigo";
	            }
	        }
	        for (int i = 0; i < arregloObra.length; i++) {
	            if (arregloObra[i] == null) {
	            	arregloObra[i] = obra;
	                return "Obra creada correctamente";
	            }
	        }
	        Obradearte[] nuevoArreglo = new Obradearte[arregloObra.length * 2];
	        for (int i = 0; i < arregloObra.length; i++) {
	            nuevoArreglo[i] = arregloObra[i];
	        }
	        nuevoArreglo[arregloObra.length] = obra;
	        arregloObra = nuevoArreglo;
	        return "Obra creada correctamente";
	    }
	 public Obradearte leerUno(String codigo) {
	        if (codigo == null || codigo.isEmpty()) {
	            return null;
	        }
	        for (Obradearte s : arregloObra) {
	            if (s != null && s.getCodigo().equals(codigo)) {
	                return s;
	            }
	        }
	        return null;
	    }
	 public Obradearte[] leerTodos() {
	        int contador = 0;
	        for (Obradearte s : arregloObra) {
	            if (s != null) {
	                contador++;
	            }
	        }
	        Obradearte[] resultado = new Obradearte[contador];
	        int indice = 0;
	        for (Obradearte s : arregloObra) {
	            if (s != null) {
	                resultado[indice++] = s;
	            }
	        }
	        return resultado;
	    }
	 public String modificar(String codigo, Obradearte obra) {
	        if (codigo == null || codigo.isEmpty() || obra == null) {
	            return "Error: Datos no validos";
	        }
	        for (int i = 0; i < arregloObra.length; i++) {
	            if (arregloObra[i] != null && arregloObra[i].getCodigo().equals(codigo)) {
	            	arregloObra[i] = obra;
	                return "Obra modificada correctamente";
	            }
	        }
	        return "Obra no encontrada";
	    }
	 public Obradearte eliminar(String codigo){
		 if (codigo == null || codigo.isEmpty()) {
			 return null;
		 }
		 for (int i = 0; i < arregloObra.length; i++) {
			 if(arregloObra[i] != null && arregloObra[i].getCodigo().equals(codigo)) {
				 Obradearte eliminada = arregloObra[i];
				 arregloObra[i] = null;
				 return eliminada;
			 }
		 }
		 return null;
	 }
	 
	 public String serializar(Obradearte[] obras, String path, String name) {
	        try {
	            FileOutputStream fos = new FileOutputStream(path + name);
	            ObjectOutputStream oos = new ObjectOutputStream(fos);
	            oos.writeObject(obras);
	            oos.close();
	            fos.close();
	            return "Archivo create!!";
	        } catch (IOException ioe) {
	            return "Error file " + ioe.getMessage();
	        }
	    }
	  public Obradearte[] deserializar(String path, String name) {
		  Obradearte[] a = null;
	        try {
	            FileInputStream fis = new FileInputStream(path + name);
	            ObjectInputStream ois = new ObjectInputStream(fis);

	            a = (Obradearte[]) ois.readObject();

	            ois.close();
	            fis.close();
	        } catch (IOException ioe) {
	            System.err.println(ioe.getMessage());
	        } catch (ClassNotFoundException c) {
	            System.err.println(c.getMessage());
	        }
	        return a;
	    }
}
