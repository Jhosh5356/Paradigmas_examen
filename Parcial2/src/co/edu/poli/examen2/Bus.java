package co.edu.poli.examen2;

public class Bus extends Vehiculo {
		
		
		private int cantidad_pasajeros;
		
		
		
		@Override
		public String toString() {
			return "─ Bus ─" + "\n" +
	                "placa: " + getPlaca() + "\n" +
	                "marca: " + getMarca() + "\n" +
	                "modelo: " + getModelo() + "\n" +
	                "capacidad: " + getCapacidad() + "\n" +
	                "cantidad_pasajeros: " + cantidad_pasajeros + "\n" +
	                "conductor: " + getConductor().getNombre();
		}

		public Bus(int cantidad_pasajeros, String placa, String marca, String modelo, int capacidad, Conductor conductor) {
		    super(placa, marca, modelo, capacidad, conductor);
		    this.cantidad_pasajeros = cantidad_pasajeros;
		}


		public int getCantidad_pasajeros() {
			return cantidad_pasajeros;
		}

		public void setCantidad_pasajeros(int cantidad_pasajeros) {
			this.cantidad_pasajeros = cantidad_pasajeros;
		}
		
		
		
		public void imprimir_pasajeros() {
			
			
		}
		
		
	}


