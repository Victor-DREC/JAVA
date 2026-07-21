package com.krakedev;

public class TestRestaurante {

	public static void main(String[] args) {
		
		Restaurante rest1 = new Restaurante();
		Restaurante rest2 = new Restaurante();
		
		System.out.println("=========Restaurante 1 por defecto========");
		System.out.println("Nombre: "+ rest1.nombre);
		System.out.println("Dirección: "+ rest1.direccion);
		System.out.println("Calificación: "+ rest1.calificacion);
		

		System.out.println("=========Restaurante 2 por defecto========");
		System.out.println("Nombre: "+ rest2.nombre);
		System.out.println("Dirección: "+ rest2.direccion);
		System.out.println("Calificación: "+ rest2.calificacion);
		
		rest1.nombre = "Las papas del sabor";
		rest1.direccion = "Machachi";
		rest1.calificacion = 8.5f;
		

		rest2.nombre = "La esquina de las papas";
		rest2.direccion = "Quito";
		rest2.calificacion = 9.6f;

		System.out.println("=========Restaurante 1========");
		System.out.println("Nombre: "+ rest1.nombre);
		System.out.println("Dirección: "+ rest1.direccion);
		System.out.println("Calificación: "+ rest1.calificacion);
		
		System.out.println("=========Restaurante 2========");
		System.out.println("Nombre: "+ rest2.nombre);
		System.out.println("Dirección: "+ rest2.direccion);
		System.out.println("Calificación: "+ rest2.calificacion);
		
		
		

	}

}
