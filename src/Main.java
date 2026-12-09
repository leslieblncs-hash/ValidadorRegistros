public class Main {

    public static void main(String[] args) {

        ValidadorRegistros sistema = new ValidadorRegistros(5);

        System.out.println("SISTEMA VALIDADOR DE REGISTROS");
        System.out.println("==============================");

        RegistroEstudiante estudiante1 =
                new RegistroEstudiante(101, "Carlos", 20, 9.5, true, 'A');

        RegistroEstudiante estudiante2 =
                new RegistroEstudiante(102, "Leslie", 19, 8.7, true, 'B');

        RegistroEstudiante estudiante3 =
                new RegistroEstudiante(103, "Jorge", 17, 7.5, false, 'C');

        RegistroEstudiante estudiante4 =
                new RegistroEstudiante(104, "Efren", 18, 11.0, true, 'A');

        RegistroEstudiante estudiante5 =
                new RegistroEstudiante(105, "Ivan", 22, 9.0, true, 'D');

        sistema.agregarRegistro(estudiante1);
        sistema.agregarRegistro(estudiante2);
        sistema.agregarRegistro(estudiante3);
        sistema.agregarRegistro(estudiante4);
        sistema.agregarRegistro(estudiante5);

        sistema.mostrarRegistros();
    }
}