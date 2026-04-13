package co.edu.poli.teheran.vista;
import java.util.Scanner;
import co.edu.poli.teheran.modelo.*;
import co.edu.poli.teheran.servicios.*;

public class Principal {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	ImplementacionOperacion servicio = new ImplementacionOperacion();
    int op = 0;

    do {
    	System.out.println("MENU");
    	System.out.println("1. Crear pintura");
    	System.out.println("2. Crear escultura");
    	System.out.println("3. Listar todas las obras");
    	System.out.println("4. Listar una obra especifica");
    	System.out.println("5. Modificar obra");
    	System.out.println("6. Eliminar obra");
    	System.out.println("7. Serializar");
    	System.out.println("8. Deserializar");
    	System.out.println("9. Slir");
    	System.out.println("Seleccione una opcion: ");
    	op = sc.nextInt();
    	sc.nextLine();

        switch (op) {

        case 1:
            System.out.println("// CREAR PINTURA \\");
            System.out.print("CODIGO: ");
            String codigo = sc.nextLine();
            System.out.print("TITULO: ");
            String titulo = sc.nextLine();
            System.out.println("FECHA DE CREACION: ");
            String fechadecreacion = sc.nextLine();
            System.out.println("TECNICA: ");
            String tecnica = sc.nextLine();
            System.out.println("ALTURA: ");
            double altura = sc.nextDouble();
            System.out.println("ANCHO: ");
            double ancho = sc.nextDouble();
            sc.nextLine();
            
            Artista artista = new Artista("Artista123", "Carlos", "Colombiano");
            Obradearte pintura = new Pintura(codigo, titulo, fechadecreacion, altura, ancho, artista, tecnica);
            
            System.out.println(servicio.crear(pintura));
            break;
        case 2:
            System.out.println("// CREAR ESCULTURA \\");
            System.out.print("CODIGO: ");
            String cod = sc.nextLine();
            System.out.print("TITULO: ");
            String tit = sc.nextLine();
            System.out.println("FECHA DE CREACION: ");
            String fechadec = sc.nextLine();
            System.out.println("MATERIAL: ");
            String material = sc.nextLine();
            System.out.println("ALTURA: ");
            double alt = sc.nextDouble();
            System.out.println("ANCHO: ");
            double anc = sc.nextDouble();
            sc.nextLine();
            
            Artista artista2 = new Artista("Artista234", "Camila", "Española");
            Obradearte escultura = new Escultura(cod, tit, fechadec, alt, anc, artista2, material);
            
            System.out.println(servicio.crear(escultura));
            break;
        case 3:
        	System.out.println("// LISTAR TODAS LAS OBRAS \\");
        	Obradearte[] obras = servicio.leerTodos();
        	for (Obradearte s : obras) {
        		System.out.println(s);
        	}
        	break;
        case 4:
        	System.out.println("// LISTAR UNA OBRA ESPECIFICA \\");
            System.out.print("Ingrese codigo de la obra: ");
            String codigoBuscar = sc.nextLine();
            Obradearte encontrada = servicio.leerUno(codigoBuscar);
            
            if (encontrada != null) {
                System.out.println(encontrada);
            } else {
                System.out.println("Obra no encontrada");
            }
            break;
        case 5: 
        	 System.out.println("// MODIFICAR OBRA  \\");
             System.out.print("Ingrese codigo de la obra a modificar: ");
             String codigoModificar = sc.nextLine();
             Obradearte obraExistente = servicio.leerUno(codigoModificar);
             
             if (obraExistente == null) {
                 System.out.println("Obra no encontrada");
                 break;
             }
             System.out.print("NUEVO TITULO: ");
             String titM = sc.nextLine();
             System.out.println("NUEVA FECHA DE CREACION: ");
             String fechadecM = sc.nextLine();
             System.out.println("NUEVA ALTURA: ");
             double altM = sc.nextDouble();
             System.out.println("NUEVO ANCHO: ");
             double ancM = sc.nextDouble();
             
             Artista artistaM = new Artista("Artista345", "Orlando", "Mexico");
             Obradearte obraModificada = new Obradearte(codigoModificar, titM, fechadecM, altM, ancM, artistaM);
             
             System.out.println(servicio.modificar(codigoModificar, obraModificada));
             break;
        case 6:
        	System.out.println("// ELIMINAR OBRA  \\");
            System.out.print("Ingrese codigo de la obra a eliminar: ");
            String codigoEliminar = sc.nextLine();
            Obradearte eliminada = servicio.eliminar(codigoEliminar);
            if (eliminada != null) {
                System.out.println("Obra eliminada");
            } else {
                System.out.println("Obra no encontrada");
            }
            break;
        case 7:
            System.out.println("// SERIALIZAR \\");
            String resultado = servicio.serializar(servicio.getArregloObra(), "", "obras.bin");
            System.out.println(resultado);
            break;

        case 8:
            System.out.println("// DESERIALIZAR \\");
            Obradearte[] cargadas = servicio.deserializar("", "obras.bin");

            if (cargadas != null) {
                servicio.setArregloObra(cargadas);
                System.out.println("Obras cargadas correctamente");

                for (Obradearte s : servicio.leerTodos()) {
                    System.out.println(s);
                }

            } else {
                System.out.println("No se pudieron cargar las obras");
            }
            break;
        case 9:
        	System.out.println("Salio del programa");
        	break;
        default:
        	System.out.println("Opcion no valida");
        }
    }while (op != 0);
    sc.close();

	}
}
