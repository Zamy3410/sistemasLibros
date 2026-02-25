public class Libro {

    private String titulo;
    private String autor;
    private int cantidadDisponible;
    private boolean prestado;

    // Constructor vacío
    public Libro() {
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, int cantidadDisponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadDisponible = cantidadDisponible;
        this.prestado = false;
    }

    // ===== GETTERS =====
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public boolean isPrestado() {
        return prestado;
    }

    // ===== SETTERS =====
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    // ===== TOSTRING =====
    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", cantidadDisponible=" + cantidadDisponible +
                ", prestado=" + (prestado ? "Sí" : "No") +
                '}';
    }

    // ===== MÉTODOS =====

    // 1. Mostrar información del libro
    public void mostrarInformacion() {
        System.out.println("=============================");
        System.out.println("Título     : " + titulo);
        System.out.println("Autor      : " + autor);
        System.out.println("Disponibles: " + cantidadDisponible);
        System.out.println("Prestado   : " + (prestado ? "Sí" : "No"));
        System.out.println("=============================");
    }

    // 2. Agregar copias al inventario
    public void agregarCopias(int cantidad) {
        if (cantidad > 0) {
            cantidadDisponible += cantidad;
            System.out.println("Se agregaron " + cantidad + " copia(s). Total disponible: " + cantidadDisponible);
        } else {
            System.out.println("La cantidad a agregar debe ser mayor a 0.");
        }
    }

    // 3. Consultar disponibilidad
    public void consultarDisponibilidad() {
        if (cantidadDisponible > 0) {
            System.out.println("El libro \"" + titulo + "\" está disponible. Copias: " + cantidadDisponible);
        } else {
            System.out.println("El libro \"" + titulo + "\" NO está disponible actualmente.");
        }
    }

    // 4. Prestar libro — retorna true si hay suficientes copias, false si no
    public boolean prestarLibro(int cantidadSolicitada) {
        if (cantidadSolicitada <= 0) {
            System.out.println("La cantidad solicitada debe ser mayor a 0.");
            return false;
        }

        if (cantidadDisponible >= cantidadSolicitada) {
            cantidadDisponible -= cantidadSolicitada;
            prestado = true;
            System.out.println("Préstamo exitoso. Se prestaron " + cantidadSolicitada + " copia(s) de \"" + titulo + "\".");
            System.out.println("Copias restantes: " + cantidadDisponible);
            return true;
        } else {
            System.out.println("No hay suficientes copias disponibles. Solicitadas: " + cantidadSolicitada + " | Disponibles: " + cantidadDisponible);
            return false;
        }
    }
}
