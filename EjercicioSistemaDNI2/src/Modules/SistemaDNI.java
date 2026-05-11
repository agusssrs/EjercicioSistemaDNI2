package Modules;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaDNI {
	private float valorStandar;
	private float valorExtranjero;
	private float masValorExpress;
	private List<Persona> lstPersonas;
	private List<LugarDeTramite> lstLugarDeTramite;
	private List<ActualizacionDNI> lstActualizacionDNI;
	
	public SistemaDNI(float valorStandar, float valorExtranjero, float masValorExpress) {
		this.valorExtranjero = valorExtranjero;
		this.valorStandar = valorStandar;
		this.masValorExpress = masValorExpress;
		
		lstPersonas = new ArrayList<Persona>();
		lstActualizacionDNI = new ArrayList<ActualizacionDNI>();
		lstLugarDeTramite = new ArrayList<LugarDeTramite>();
	}
	
	public Persona traerPersona(long dni) {
		Persona aux = null;
		int i = 0;
		
		while(aux == null && i < lstPersonas.size()) {
			if(lstPersonas.get(i).getDni() == dni ) {
				aux= lstPersonas.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	public boolean agregarPersona(long dni, String apellido, String nombre, LocalDate fechaNacimiento, boolean esArgentino) throws Exception{
		boolean agregado;
		if(traerPersona(dni) != null) {
			agregado = false;
		} else {
			int id;
			if(lstPersonas.size() == 0) {
				id = 1;
			} else {
				id = lstPersonas.getLast().getId() + 1;
			}
			Persona persona = new Persona(id, dni, apellido, nombre, fechaNacimiento, esArgentino);
			lstPersonas.add(persona);
			agregado = true;
		}
		return agregado;
	}
	
	public LugarDeTramite traerLugar(int id) {
		LugarDeTramite aux = null;
		int i = 0;
		
		while(aux == null && i<lstLugarDeTramite.size()) {
			if(lstLugarDeTramite.get(i).getId() == id) {
				aux = lstLugarDeTramite.get(i);
			}
			i++;
		}
		
		return aux;
	}
	
	public boolean agregarLugar(String nombre) {
		int id;
		if(lstLugarDeTramite.size() == 0) {
			id = 1;
		} else {
			id = lstLugarDeTramite.getLast().getId() + 1;
		}
		LugarDeTramite lugar = new LugarDeTramite(id, nombre);
		return lstLugarDeTramite.add(lugar);
	}
	
	public List<ActualizacionDNI> traerActualizacion(LocalDate fecha, LugarDeTramite lugarDeTramite) {
		List <ActualizacionDNI> listaAux = new ArrayList<ActualizacionDNI>();
		
		for(int i = 0; i<lstActualizacionDNI.size(); i++) {
			if(lstActualizacionDNI.get(i).getFecha().equals(fecha) && lstActualizacionDNI.get(i).getLugarDeTramite().equals(lugarDeTramite)) {
				listaAux.add(lstActualizacionDNI.get(i)); 
			}
		}
		
		return listaAux;
	}
	
	public boolean agregarActualizacion(LugarDeTramite lugarDeTramite, LocalDate fecha,Persona persona, boolean esExpress) {
		int id;
		int edad = persona.calcularEdad(fecha);
		float costoActualizacion = 0;
		if(lstActualizacionDNI.size() == 0) {
			id = 1;
		} else {
			id = lstActualizacionDNI.getLast().getId() + 1;
		}
		
		if(edad < 18 && edad > 75 && persona.esArgentino() == true) {
			costoActualizacion = 0;
		} else if(edad < 18 && edad > 75 && esExpress == true && persona.esArgentino() == true){
			costoActualizacion = masValorExpress;
		}
		
		if(edad >= 18 || edad<=75 && persona.esArgentino() == true) {
			costoActualizacion = valorStandar;
		} else if(edad >= 18 || edad<=75 && persona.esArgentino() == true && esExpress == true) {
			costoActualizacion = valorStandar + masValorExpress;
		}
		
		if(persona.esArgentino() == false) {
			costoActualizacion = valorExtranjero;
		} else if(persona.esArgentino() == false && esExpress) {
			costoActualizacion = valorExtranjero + masValorExpress;
		}
		
		ActualizacionDNI nuevo = new ActualizacionDNI(id,lugarDeTramite, fecha, persona, costoActualizacion, esExpress);
		return lstActualizacionDNI.add(nuevo);
	}
	
	public float calcularRecaudacion(LocalDate fecha, LugarDeTramite lugar) {
		List <ActualizacionDNI> listaAux = traerActualizacion(fecha, lugar);
		float total = 0;
		for(int i = 0; i < listaAux.size(); i++) {
			total = listaAux.get(i).getCostoActualizacion() + total;
		}
		
		return total;
	}

	public List<Persona> getListaPersonas(){return lstPersonas;}
	public List<LugarDeTramite> getListaLugarDeTramite(){return lstLugarDeTramite;}
	public List<ActualizacionDNI> getActualizacionDNI(){return lstActualizacionDNI;}
	
	@Override
	public String toString() {
		return "SistemaDNI [valorStandar=" + valorStandar + ", valorExtranjero=" + valorExtranjero
				+ ", masValorExpress=" + masValorExpress + ", lstPersonas=" + lstPersonas + ", lstLugarDeTramite="
				+ lstLugarDeTramite + ", lstActualizacionDNI=" + lstActualizacionDNI + "]";
	}
	
	
}
