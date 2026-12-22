
static void imprimeInput(Object obj) {
	if(obj instanceof Empleado emp && emp.apellido1().startsWith("A")) {
		//Empleado emp = (Empleado) obj;
		IO.println(emp);
	} else if (obj instanceof Estudiante est) {
		//Estudiante est = (Estudiante) obj;
		IO.println(est);
	}else {
		IO.println("El objeto recibido es invalido");
	}
}

void main() {
	Empleado empleado1 = new Empleado("Ana", "García", "López", Genero.MUJER, Dpto.RRHH);
	Empleado empleado2 = new Empleado("Luis", "Martínez", "Pérez", Genero.HOMBRE, Dpto.INFORMATICA);
	Empleado empleado3 = new Empleado("Alex", "Sánchez", "Ruiz", Genero.OTRO, Dpto.CONTABILIDAD);

	Estudiante estudiante1 = new Estudiante("Carlos", "Díaz", "Moreno", Genero.HOMBRE, Facultad.MEDICINA);
	Estudiante estudiante2 = new Estudiante("Laura", "Fernández", "Gómez", Genero.MUJER, Facultad.INFORMATICA);
	Estudiante estudiante3 = new Estudiante("Alex", "Torres", "Navarro", Genero.OTRO, Facultad.INGENIERIA);
	
	imprimeInput(estudiante1);
	imprimeInput(empleado1);
}
