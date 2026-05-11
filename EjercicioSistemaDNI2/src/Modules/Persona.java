package Modules;

import java.time.LocalDate;
import java.util.Objects;

public class Persona {
	private int id;
	private long dni;
	private String apellido;
	private String nombre;
	private LocalDate fechaNacimiento;
	private boolean esArgentino;
	
	public Persona(int id, long dni, String apellido, String nombre, LocalDate fechaNacimiento, boolean esArgentino) throws Exception{
		this.id = id;
		this.dni = dni;
		this.apellido = apellido;
		this.nombre = nombre;
		setFechaNacimiento(fechaNacimiento);
		this.esArgentino = esArgentino;
	}
	
	public int calcularEdad(LocalDate fecha) {
		int edad = fecha.getYear() - fechaNacimiento.getYear();
		
		if(fecha.getMonthValue() < fechaNacimiento.getMonthValue() || (fecha.getMonthValue() == fechaNacimiento.getMonthValue() && fecha.getDayOfMonth() < fechaNacimiento.getDayOfMonth())) {
			edad--;
		}
		
		return edad;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public long getDni() {
		return dni;
	}

	public void setDni(long dni) {
		this.dni = dni;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) throws Exception{
		if(fechaNacimiento.isAfter(LocalDate.now())) {
			throw new Exception("Error: "+fechaNacimiento+" fecha de nacimiento invalida");
		}
		this.fechaNacimiento = fechaNacimiento;
	}

	public boolean esArgentino() {
		return esArgentino;
	}

	public void setEsArgentino(boolean esArgentino) {
		this.esArgentino = esArgentino;
	}

	@Override
	public String toString() {
		return "\nPersona [id=" + id + ", dni=" + dni + ", apellido=" + apellido + ", nombre=" + nombre
				+ ", fechaNacimiento=" + fechaNacimiento + ", esArgentino=" + esArgentino + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(apellido, dni, esArgentino, fechaNacimiento, id, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(apellido, other.apellido) && dni == other.dni && esArgentino == other.esArgentino
				&& Objects.equals(fechaNacimiento, other.fechaNacimiento) && id == other.id
				&& Objects.equals(nombre, other.nombre);
	}
}
