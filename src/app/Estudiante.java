package app;

public class Estudiante extends Persona {
    private String carrera;

    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);  // Llama al constructor del padre
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    // Sobrescribir método (polimorfismo se introduce aquí brevemente)
    @Override
    public void saludar() {
        super.saludar();  // Llama al método del padre
        System.out.println("Estudio " + carrera + ".");
    }
}
