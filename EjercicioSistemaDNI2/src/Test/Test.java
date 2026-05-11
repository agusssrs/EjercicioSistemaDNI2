package Test;

import java.time.LocalDate;

import Modules.SistemaDNI;

public class Test {
	public static void main(String[] args) {
		SistemaDNI sistema = new SistemaDNI(7500, 14000, 11000);
		System.out.println(sistema);
		System.out.println("\n\n");
		try {
			sistema.agregarPersona(11111111, "Romero", "Juliana", LocalDate.of(1951, 04, 01), true);
			sistema.agregarPersona(22222222, "Lorca", "Marcos", LocalDate.of(2008, 03, 02), true);
			sistema.agregarPersona(33333333, "Gomez", "Juan", LocalDate.of(1982, 03, 25), false);
			sistema.agregarPersona(44444444, "Campos", "Maria", LocalDate.of(2014, 04, 07), true);
			sistema.agregarPersona(55555555, "Rodriguez", "Monica", LocalDate.of(1934, 02, 20), true);
			//sistema.agregarPersona(66666666, "Romero", "Maria", LocalDate.of(2026, 09, 12), true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(sistema);
		
		System.out.println("\n\nPersona: ");
		System.out.println(sistema.traerPersona(22222222));
		System.out.println("edad: ");
		System.out.println(sistema.traerPersona(22222222).calcularEdad(LocalDate.of(2026, 05,06)));
		
		
		System.out.println("\n\n");
		
		sistema.agregarLugar(" Laprida N642 Lomas de Zamora");
		sistema.agregarLugar(" Av.Paseo Colon 1093 CABA");
		sistema.agregarLugar(" Miguel Cane N112 Lanus");
		
		System.out.println(sistema.traerLugar(3));
		
		sistema.agregarActualizacion(sistema.traerLugar(2), LocalDate.of(2026, 04, 07), sistema.traerPersona(33333333), true);
		sistema.agregarActualizacion(sistema.traerLugar(2), LocalDate.of(2026, 04, 29), sistema.traerPersona(11111111), false);
		sistema.agregarActualizacion(sistema.traerLugar(2), LocalDate.of(2026, 04, 29), sistema.traerPersona(22222222), false);
		sistema.agregarActualizacion(sistema.traerLugar(2), LocalDate.of(2026, 04, 29), sistema.traerPersona(44444444), false);
		sistema.agregarActualizacion(sistema.traerLugar(1), LocalDate.of(2026, 04, 29), sistema.traerPersona(55555555), true);
		System.out.println("\n\n");
		System.out.println(sistema.getActualizacionDNI());
		System.out.println("\n\n");
		System.out.println(sistema.traerActualizacion(LocalDate.of(2026, 04, 29), sistema.traerLugar(2)));
	
		System.out.println("\n\nRecaudacion");
		System.out.println(sistema.calcularRecaudacion(LocalDate.of(2026, 04, 29), sistema.traerLugar(2)));
	}
}
