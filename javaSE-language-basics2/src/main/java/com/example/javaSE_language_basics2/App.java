void main() {
	IO.println("Hola mundo!!!");
	
	int x = 3;
	double y = 3.4;
	String nombre = "Mario";
	
    var persona1 = new Persona();
    
    persona1.setNombre("Susana");
    
    
    var persona2 = new Persona();
    
    persona2.setNombre("Susana");
    
    boolean cmpPersona = persona1.equals(persona2);
    
    if (cmpPersona)
    	IO.println("El contenido de persona1 y persona2 es el mismo");
    else
    	IO.print("el contenido es diferente");
}