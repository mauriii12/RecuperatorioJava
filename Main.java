public class Main {

    public static void main(String[] args) {

        
         
        Biblioteca biblioteca = new Biblioteca("La turns", 100);

        Libro libro1 = new Libro("Caperucita roja", 2000, "Julio Borges");
        Libro libro2 = new Libro("Pato nato", 1990, "German Lopez");
        Libro libro3 = new Libro("Carrito imparable", 2018, "Jorge Benavides");
        Revista revista1 = new Revista("Elecciones 2025", 2025, 1);
        Revista revista2 = new Revista("Volviendo al Pasado", 2020, 5);
        Revista revista3 = new Revista("La Paz se quiebra", 1945, 2);

        biblioteca.agregarPublicacion(libro1);
        biblioteca.agregarPublicacion(libro2);
        biblioteca.agregarPublicacion(libro3);
        biblioteca.agregarPublicacion(revista1);
        biblioteca.agregarPublicacion(revista2);
        biblioteca.agregarPublicacion(revista3);

    biblioteca.ordenarPorAnioDesc();
     System.out.println("Libros ordenados por anio");
    biblioteca.mostrarCatalogo();

   System.out.println();
    biblioteca.buscarPorTitulo("Caperucita roja");
   
    IGestionPrestamos usuario1 = new Usuario("Mauricio", 3);

        // 5. Registrar préstamos
        usuario1.agregarPrestamo(revista1);
        usuario1.agregarPrestamo(new Revista("Exploracion bajo el mar", 2023, 58));

        // 6. Mostrar préstamos
        System.out.println("\n--- Préstamos registrados ---");
        usuario1.mostrarPrestamos();
    }

    }
