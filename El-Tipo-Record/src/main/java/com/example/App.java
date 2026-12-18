import java.math.BigDecimal;
import java.time.LocalDate;
import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {
	/*
	 * Ejemplo del tipo BigDecimal, especialmente creado para almacenar currency (moneda)
	 * creation o Instansiasion  de un objeto de record estudiante
	 * SIN el patron Builder de Lombok
	 */
	BigDecimal salario;
	
	
	salario = new BigDecimal(30025.25);
	

	
	// Crear 5 estudiantes: 3 femeninas y 2 masculinos
	Estudiante estudiante1 = new Estudiante(
			"Lucía", "García", "Martínez", Genero.MUXER, 5,
			LocalDate.of(2025, 9, 1), LocalDate.of(2004, 3, 15),
			Facultad.INFORMATICO, new BigDecimal("1500.00"));
	
	Estudiante estudiante2 = new Estudiante(
			"María", "López", "Sánchez", Genero.MUXER, 6,
			LocalDate.of(2025, 9, 1), LocalDate.of(2003, 7, 22),
			Facultad.ARTE, new BigDecimal("1200.00"));
	
	Estudiante estudiante3 = new Estudiante(
			"Elena", "Fernández", "Ruiz", Genero.MUXER, 4,
			LocalDate.of(2025, 9, 1), LocalDate.of(2005, 1, 10),
			Facultad.FISICO, new BigDecimal("1800.00"));
	
	Estudiante estudiante4 = new Estudiante(
			"Carlos", "Pérez", "Gómez", Genero.HOMBRE, 5,
			LocalDate.of(2025, 9, 1), LocalDate.of(2004, 11, 3),
			Facultad.INFORMATICO, new BigDecimal("0.00"));
	
	Estudiante estudiante5 = new Estudiante(
			"Javier", "Sánchez", "Díaz", Genero.HOMBRE, 6,
			LocalDate.of(2025, 9, 1), LocalDate.of(2003, 5, 28),
			Facultad.FISICO, new BigDecimal("900.00"));
	
	IO.println(estudiante1);
	IO.println(estudiante2);
	IO.println(estudiante3);
	IO.println(estudiante4);
	IO.println(estudiante5);

	// Imprimir el salario de cada estudiante
	Estudiante[] estudiantes = {estudiante1, estudiante2, estudiante3, estudiante4, estudiante5};
	for (Estudiante estudiante : estudiantes) {
		IO.println("Salario de " + estudiante.nombre() + " " + estudiante.apellido1() + ": " + salario);
	}
}
