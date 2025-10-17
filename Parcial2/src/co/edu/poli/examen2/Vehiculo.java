package co.edu.poli.examen2;

import java.io.Serializable;

public class Vehiculo implements Serializable{


		private String placa;
		
		private String marca;
		
		private String modelo;
		
		private int capacidad;
		
		private Conductor conductor;
		
		
		
		
		@Override
		public String toString() {
			
			return "─────Vehiculo ─────" + "\n" + 
					"placa: " + placa + "\n" + 
					"marca:" + marca + "\n" + 
					"modelo:" + modelo + "\n" + 
					"capacidad:" + capacidad + "\n" +
					"conductor:" + conductor.getNombre();
		}


		public Vehiculo(String placa, String marca, String modelo, int capacidad, Conductor conductor) {
			super();
			this.placa = placa;
			this.marca = marca;
			this.modelo = modelo;
			this.capacidad = capacidad;
			this.conductor = conductor;
		}


		public String getPlaca() {
			return placa;
		}


		public void setPlaca(String placa) {
			this.placa = placa;
		}


		public String getMarca() {
			return marca;
		}


		public void setMarca(String marca) {
			this.marca = marca;
		}


		public String getModelo() {
			return modelo;
		}


		public void setModelo(String modelo) {
			this.modelo = modelo;
		}


		public double getCapacidad() {
			return capacidad;
		}


		public void setCapacidad(int capacidad) {
			this.capacidad = capacidad;
		}


		public Conductor getConductor() {
			return conductor;
		}


		public void setConductor(Conductor conductor) {
			this.conductor = conductor;
		}
		
		
		
		public void imprimir_datos() {
			
		}
	}


