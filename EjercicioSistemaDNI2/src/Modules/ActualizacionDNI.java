package Modules;

import java.time.LocalDate;
import java.util.Objects;

public class ActualizacionDNI {
	private int id;
	private LocalDate fecha;
	private LugarDeTramite lugarDeTramite;
	private Persona persona;
	private float costoActualizacion;
	private boolean esExpress;
	
	public ActualizacionDNI(int id, LugarDeTramite lugarDeTramite, LocalDate fecha,Persona persona, float costoActualizacion, boolean esExpress) {
		this.id = id;
		this.lugarDeTramite = lugarDeTramite;
		this.fecha = fecha;
		this.persona = persona;
		this.costoActualizacion = costoActualizacion;
		this.esExpress = esExpress;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LugarDeTramite getLugarDeTramite() {
		return lugarDeTramite;
	}

	public void setLugarDeTramite(LugarDeTramite lugarDeTramite) {
		this.lugarDeTramite = lugarDeTramite;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public float getCostoActualizacion() {
		return costoActualizacion;
	}

	public void setCostoActualizacion(float costoActualizacion) {
		this.costoActualizacion = costoActualizacion;
	}

	public boolean isEsExpress() {
		return esExpress;
	}

	public void setEsExpress(boolean esExpress) {
		this.esExpress = esExpress;
	}

	@Override
	public int hashCode() {
		return Objects.hash(costoActualizacion, esExpress, fecha, id, lugarDeTramite, persona);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ActualizacionDNI other = (ActualizacionDNI) obj;
		return Float.floatToIntBits(costoActualizacion) == Float.floatToIntBits(other.costoActualizacion)
				&& esExpress == other.esExpress && Objects.equals(fecha, other.fecha) && id == other.id
				&& Objects.equals(lugarDeTramite, other.lugarDeTramite) && Objects.equals(persona, other.persona);
	}

	@Override
	public String toString() {
		return "\nActualizacionDNI [id=" + id + ", fecha=" + fecha + ", lugarDeTramite=" + lugarDeTramite + ", persona="
				+ persona + ", costoActualizacion=" + costoActualizacion + ", esExpress=" + esExpress + ", Edad el dia del tramite:" + persona.calcularEdad(fecha) + "]";
	}
}
