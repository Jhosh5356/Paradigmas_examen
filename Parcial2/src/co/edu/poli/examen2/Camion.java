package co.edu.poli.examen2;

public class Camion extends Vehiculo {


		private String tipo_mercancia;

		
		
		@Override
		public String toString() {
			return "─ Camion ─" + "\n" +
	                "placa: " + getPlaca() + "\n" +
	                "marca: " + getMarca() + "\n" +
	                "modelo: " + getModelo() + "\n" +
	                "capacidad: " + getCapacidad() + "\n" +
	                "tipo_mercancia: " + tipo_mercancia + "\n" +
	                "conductor: " + getConductor().getNombre();
		}

		public Camion(String placa, String marca, String modelo, int capacidad, Conductor conductor, String tipo_mercancia) {
	        super(placa, marca, modelo, capacidad, conductor); 
	        this.tipo_mercancia = tipo_mercancia;
	    }

		public String getTipo_mercancia() {
			return tipo_mercancia;
		}

		public void setTipo_mercancia(String tipo_mercancia) {
			this.tipo_mercancia = tipo_mercancia;
		}
		
		
		
		public void mostrar_datos() {
			super.imprimir_datos();
			
		}
	}


