package co.edu.poli.examen2;

import java.io.Serializable;

public class Conductor implements Serializable{
		
		
		private String id;
		
		private String nombre;
		
		private boolean licencia;
		
		
		@Override
		public String toString() {
			return "─ Conductor ─" + "\n" + 
					"id: " + id + "\n" + 
					"nombre: " + nombre + "\n" +
					"licencia: " + licencia + "\n";
		}
		
		
		public Conductor(String id, String nombre, boolean licencia) {
			super();
			this.id = id;
			this.nombre = nombre;
			this.licencia = licencia;
		}


		public String getId() {
			return id;
		}


		public void setId(String id) {
			this.id = id;
		}


		public String getNombre() {
			return nombre;
		}


		public void setNombre(String nombre) {
			this.nombre = nombre;
		}


		public boolean isLicencia() {
			return licencia;
		}


		public void setLicencia(boolean licencia) {
			this.licencia = licencia;
		}
		
		
		
		//SIN METODO
		
		
	}


