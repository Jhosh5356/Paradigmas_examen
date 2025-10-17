package co.edu.poli.examen2.servicios;

import co.edu.poli.examen2.Vehiculo;

import java.io.Serializable;

public class ImplementacionOperacionCRUD implements OperacionCRUD, Serializable {

    private Vehiculo[] arr_Vehiculos;
    
    private int contador;

    public ImplementacionOperacionCRUD(int tamannyo) {
        
    	arr_Vehiculos = new Vehiculo[tamannyo];
        contador = 0;
    }

    @Override
    public void crear(Object objeto) {
        
    	if (contador < arr_Vehiculos.length) {
        	
    		arr_Vehiculos[contador] = (Vehiculo) objeto;
            
    		contador++;
        
    	} else {
           
    		System.out.println("Espacio lleno.");
        }
    }

    @Override
    public Object leer(String placa) {
        
    	for (Vehiculo vehiculos : arr_Vehiculos) {
           
    		if (vehiculos != null && vehiculos.getPlaca().equalsIgnoreCase(placa)) {
               
    			return vehiculos;
            }
        }
       
    	return null;
    }

    @Override
    public void actualizar(String placa, Object objeto) {
       
    	for (int i = 0; i < arr_Vehiculos.length; i++) {
            
        	if (arr_Vehiculos[i] != null && arr_Vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
        		
        		arr_Vehiculos[i] = (Vehiculo) objeto;
                
        		System.out.println("Vehículo actualizado correctamente.");
                
        		return;
            }
        }
        System.out.println("Vehículo con placas " + placa + "no ha sido encontrado.");
    }

    @Override
    public void eliminar(String placa) {
        
    	for (int i = 0; i < arr_Vehiculos.length; i++) {
            
    		if (arr_Vehiculos[i] != null && arr_Vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                
    			arr_Vehiculos[i] = null;
                
    			System.out.println("Vehículo eliminado.");
                
    			return;
            }
        }
        System.out.println("El vehículo con esa placa no se encontró.");
    }

    @Override
    public void listar() {
        
    	boolean vacio = true;
        
    	for (Vehiculo ve : arr_Vehiculos) {
            
    		if (ve != null) {
            
    			System.out.println(ve);
                
    			vacio = false;
            }
        }
        
    	if (vacio) {
        
    		System.out.println("No hay vehículos registrados.");
        }
    }
}
