public class RegistroEstudiante {

    private int matricula;
    private String nombre;
    private int edad;
    private double promedio;
    private boolean inscrito;
    private char grupo;

    public RegistroEstudiante(int matricula, String nombre, int edad,
                              double promedio, boolean inscrito, char grupo) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
        this.inscrito = inscrito;
        this.grupo = grupo;
    }

    public boolean validar() {
        return matricula > 0 &&
                nombre != null && !nombre.trim().isEmpty() &&
                edad >= 15 && edad <= 100 &&
                promedio >= 0 && promedio <= 10 &&
                (grupo == 'A' || grupo == 'B' || grupo == 'C');
    }

    public void mostrarDatos() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
        System.out.println("Inscrito: " + inscrito);
        System.out.println("Grupo: " + grupo);
        System.out.println("Estado: " + (validar() ? "Válido" : "Inválido"));
        System.out.println("---------------------------");
    }
}