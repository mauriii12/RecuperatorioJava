
    public class Usuario implements IGestionPrestamos {
    private String nombre;
    private Publicacion[] prestamos;
    private int cantidadPrestamos;

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getCantidadPrestamos(){
        return cantidadPrestamos;
    }

    public void setCantidadPrestamos(int cantidadPrestamos){
        this.cantidadPrestamos = cantidadPrestamos;
    }

    public Usuario(String nombre, int cantidadMaxPrestamos) {
        this.nombre = nombre;
        prestamos = new Publicacion[cantidadMaxPrestamos];
        cantidadPrestamos = 0;
    }

    
    public void agregarPrestamo(Publicacion p) {
        if (cantidadPrestamos < prestamos.length) {
            prestamos[cantidadPrestamos] = p;
            cantidadPrestamos++;
        } else {
            System.out.println("Límite de préstamos alcanzado");
        }
    }

    

        @Override
    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + nombre + ":");
        for (int i = 0; i < cantidadPrestamos; i++) {
            Publicacion p = prestamos[i];
            String tipo = "";
            if (p instanceof Libro) {
                tipo = ((Libro)p).tipoPrestamo();
            } else if (p instanceof Revista) {
                tipo = ((Revista)p).tipoPrestamo();
            }
            System.out.println(p.mostrarDatos() + " → " + tipo);
        }
    }
    }



