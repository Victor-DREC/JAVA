package com.krakedev;

public class TestPlato {

	public static void main(String[] args) {
		
		Plato platoA = new Plato();
		Plato platoB = new Plato();
		Plato platoC = new Plato();
		
		System.out.println("======Pato A por defecto======");
		System.out.println("Nombre: "+ platoA.nombre);
		System.out.println("Tipo: "+ platoA.tipo);
		System.out.println("Precio: $"+ platoA.precio);
		System.out.println("Disponible: "+ platoA.disponible);
		
		System.out.println("======Pato B por defecto======");
		System.out.println("Nombre: "+ platoB.nombre);
		System.out.println("Tipo: "+ platoB.tipo);
		System.out.println("Precio: $"+ platoB.precio);
		System.out.println("Disponible: "+ platoB.disponible);
		
		System.out.println("======Pato C por defecto======");
		System.out.println("Nombre: "+ platoC.nombre);
		System.out.println("Tipo: "+ platoC.tipo);
		System.out.println("Precio: $"+ platoC.precio);
		System.out.println("Disponible: "+ platoC.disponible);
		
		platoA.nombre = "Asado";
		platoA.tipo = "Plato Fuerte";
		platoA.precio =10f;
		platoA.disponible = false;
		
		platoB.nombre = "Consome";
		platoB.tipo = "Entrada";
		platoB.precio =2.50f;
		platoB.disponible = true;
		
		platoC.nombre = "Pastel";
		platoC.tipo = "Postre";
		platoC.precio =2f;
		platoC.disponible = true;
		
		
		System.out.println("======Pato A======");
		System.out.println("Nombre: "+ platoA.nombre);
		System.out.println("Tipo: "+ platoA.tipo);
		System.out.println("Precio: $"+ platoA.precio);
		if (platoA.disponible) {
		    System.out.println("El plato esta disponible.");
		} else {
		    System.out.println("El plato no esta disponible.");
		}
		
		System.out.println("======Pato B======");
		System.out.println("Nombre: "+ platoB.nombre);
		System.out.println("Tipo: "+ platoB.tipo);
		System.out.println("Precio: $"+ platoB.precio);
		if (platoB.disponible) {
		    System.out.println("El plato esta disponible.");
		} else {
		    System.out.println("El plato no esta disponible.");
		}
		
		System.out.println("======Pato C======");
		System.out.println("Nombre: "+ platoC.nombre);
		System.out.println("Tipo: "+ platoC.tipo);
		System.out.println("Precio: $"+ platoC.precio);
		if (platoC.disponible) {
		    System.out.println("El plato esta disponible.");
		} else {
		    System.out.println("El plato no esta disponible.");
		}

	}

}
