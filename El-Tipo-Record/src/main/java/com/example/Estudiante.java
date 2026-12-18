/*El tipo Redcord no lo busques en la documentacion de Java 8 porque es posterior:
 * automatiza todo lo que normalmente hacemos con una clase bien disenada, que:
 * 
 *  1. automaticamente las propiedades les pone modificador de acceso privado.
 *  
 *  2. genera los metodos de acceso con el mismo nombre que las propiedades del Record, solo los
 *  equivalente a los getter
 *  
 *  3. Genera los constructores sin parametro y el que inclue todos los campos del record.
 *  
 *  4. Genera los metodos toString(), equals and hashCode()
 *  
 *  Entonses ya no se nesesitan las clases?
 *  RTA: Si, se siguen nececitando en aquellas situaciones donde sea necesario modificar el objeto creado, porque el Record es
 *  IMUTABLE (una vez creado no se puede modificar)
 *  
 *  El Record tampoco se puede heradar ni el herada de nadie
 *  
 *  El Record si puede implementar interface (NO hemos estudiando las interfaces todavia)
 *  
 *  El Record es especialmente util para los DTOs (Data Transfer Object) que
 *  tampoco hemos estudiado todavia
 *  
 *  para que el Record nesecita de lombok?
 *  
 *  En principio Para NADA, pero si utilizas el Patron Builder del Lombok te facilita la creacion o instanciacion
 * 
 */
package com.example;

import java.time.LocalDate;
import java.math.BigDecimal;

public record Estudiante(
		String nombre, 
		String apellido1, 
		String apellido2,
		Genero genero,
		int totalAsignaturas,
		LocalDate fechaAlta,
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca) 

{

}
