package app;

public class Principal {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan", 25);
        persona1.saludar();  // Salida: Hola, soy Juan y tengo 25 años.

        persona1.setEdad(26);
        persona1.saludar();  // Salida actualizada

        Estudiante estudiante1 = new Estudiante("Ana", 20, "Informática");
        estudiante1.saludar();  // Salida: Hola, soy Ana y tengo 20 años. Estudio Informática.
    }
}
