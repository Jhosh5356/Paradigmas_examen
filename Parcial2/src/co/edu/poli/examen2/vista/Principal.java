package co.edu.poli.examen2.vista;

import co.edu.poli.examen2.Vehiculo;
import co.edu.poli.examen2.Camion;
import co.edu.poli.examen2.Bus;
import co.edu.poli.examen2.Conductor;
import co.edu.poli.examen2.servicios.OperacionCRUD;
import co.edu.poli.examen2.servicios.ImplementacionOperacionCRUD;

import java.util.Scanner;
import java.io.*;

public class Principal {

    public static void main(String[] args) {

        // ─────── CONDUCTOR PREDEFINIDO ───────
        Conductor conductor1 = new Conductor("C006", "Fernando Alcantara", true);

        // ─────── VEHÍCULOS ───────
        Vehiculo vehiculos1 = new Camion("HJB534", "Volvo", "FMXMax", 63, conductor1, "Carga pesada");
        
        Vehiculo vehiculos2 = new Bus(9, "TPS953", "Hyundai", "Staria", 11, conductor1);


        // ─────── CRUD ───────
        OperacionCRUD crud = new ImplementacionOperacionCRUD(5);
        
        crud.crear(vehiculos1);
        crud.crear(vehiculos2);

        Scanner sc = new Scanner(System.in);
        
        int opcion;
        
        do {
            System.out.println("\n─────── MENÚ DE VEHÍCULOS ───────");
            System.out.println("1. Crear vehículo");
            System.out.println("2. Leer vehículo con placa");
            System.out.println("3. Actualizar vehículo");
            System.out.println("4. Eliminar vehículo");
            System.out.println("5. Listar todo");
            System.out.println("6. Serializar"); //guardar
            System.out.println("7. Deserializar"); //leer
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción → ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            
            switch (opcion) {
                
            case 1:
                    System.out.print("Ingrese tipo (camion/bus): ");
                    String tipo = sc.nextLine();
                    
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    
                    System.out.print("Capacidad máxima: ");
                    int capacidad = sc.nextInt();
                    
                    sc.nextLine(); 

                    Vehiculo nuevo = null;

                    if (tipo.equalsIgnoreCase("camion")) {
                        
                    	System.out.print("Tipo de mercancía: ");
                        
                    	String merc = sc.nextLine();
                        
                    	nuevo = new Camion(placa, marca, modelo, capacidad, conductor1, merc);
                    
                    	} else if (tipo.equalsIgnoreCase("bus")) {
                    
                    		System.out.print("Cantidad de pasajeros: ");
                        
                    		int cant = sc.nextInt();
                        
                    		sc.nextLine();
                        
                    		nuevo = new Bus(cant, placa, marca, modelo, capacidad, conductor1);
                    	}

                    crud.crear(nuevo);
                    System.out.println("Vehículo creado correctamente.");
                    break;

            case 2:
                    
                	System.out.print("Ingrese placa a buscar: ");
                    
                	String read_placa = sc.nextLine();
                    
                	Vehiculo read_vehiculo = (Vehiculo) crud.leer(read_placa);
                    
                	System.out.println("Resultado: " + read_vehiculo);
                    break;

            case 3:
                	
                    System.out.print("Ingrese la placa para actualizar: ");
                    
                    String placa_update = sc.nextLine();
                    
                    System.out.print("Nueva marca: ");
                    
                    String marca_update = sc.nextLine();
                    
                    System.out.print("Nuevo modelo: ");
                    
                    String modelo_update = sc.nextLine();
                    
                    Vehiculo update = new Camion(placa_update, marca_update, modelo_update, 10000, conductor1, "Refrigerados");
                    
                    crud.actualizar(placa_update, update);
                    
                    System.out.println("Vehículo actualizado correctamente.");
                    
                    break;

            case 4:
                    System.out.print("Ingrese la placa para eliminar: ");
                    
                    String placa_delete = sc.nextLine();
                    
                    crud.eliminar(placa_delete);
                    
                    System.out.println("Vehículo eliminado.");
                    
                    break;

            case 5:
                    System.out.println("─────── Lista de Vehículos ───────");
                    
                    crud.listar();
                    
                    break;

            case 6:
                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("vehiculos.txt"))) {
                        
                    	oos.writeObject(crud);
                        
                    	System.out.println("Datos serializados correctamente.");
                    
                    } catch (IOException excep) {
                        
                    	excep.printStackTrace();
                    
                    }
                   
                    break;

                case 7:
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("vehiculos.txt"))) {
                        
                    	ImplementacionOperacionCRUD deserializado = (ImplementacionOperacionCRUD) ois.readObject();
                        
                    	System.out.println("Datos deserializados correctamente:");
                        
                    	deserializado.listar();
                    } catch (IOException | ClassNotFoundException e) {
                       
                    	e.printStackTrace();
                    }
                    
                    break;

                case 8:
                    
                	System.out.println("Ha salido del sistema correctamente.");
                    
                	break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 8);

        sc.close();
    }
}

