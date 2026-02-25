

public class Main {
    public static void main(String[] args) {

        // Crear un libro
        Libro libro = new Libro("El Quijote", "Miguel de Cervantes", 3);

        // 1. Mostrar información
        libro.mostrarInformacion();

        // 2. Agregar copias
        libro.agregarCopias(2);

        // 3. Consultar disponibilidad
        libro.consultarDisponibilidad();

        // 4. Prestar libro — caso exitoso
        boolean resultado = libro.prestarLibro(4);
        System.out.println("¿Préstamo realizado? " + resultado);

        System.out.println();

        // 4. Prestar libro — sin suficientes copias
        boolean resultado2 = libro.prestarLibro(10);
        System.out.println("¿Préstamo realizado? " + resultado2);

        System.out.println();

        // Mostrar estado final
        libro.mostrarInformacion();
    }
}