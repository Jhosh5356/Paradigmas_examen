package co.edu.poli.examen2.servicios;

public interface OperacionCRUD {
    
	void crear(Object objeto);
    
	Object leer(String placa);
    
	void actualizar(String placa, Object objeto);
    
	void eliminar(String placa);
    
	void listar();
}

