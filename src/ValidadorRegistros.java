public class ValidadorRegistros {

    private RegistroEstudiante[] registros;
    private int cantidad;

    public ValidadorRegistros(int capacidad) {
        registros = new RegistroEstudiante[capacidad];
        cantidad = 0;
    }

    public boolean agregarRegistro(RegistroEstudiante estudiante) {

        if (estudiante == null || !estudiante.validar()) {
            System.out.println("Registro inválido. No se puede agregar.");
            return false;
        }

        if (cantidad >= registros.length) {
            System.out.println("No hay espacio disponible.");
            return false;
        }

        registros[cantidad] = estudiante;
        cantidad++;

        System.out.println("Registro agregado correctamente.");
        return true;
    }

    public void mostrarRegistros() {

        System.out.println("\n===== REGISTROS DE ESTUDIANTES =====");

        for (int i = 0; i < cantidad; i++) {
            registros[i].mostrarDatos();
        }
    }
}