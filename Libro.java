public class Libro extends Publicacion {
    
    private String autor;


    public Libro(String titulo,int anioPublicacion,String autor){
        super(titulo, anioPublicacion);
        this.autor = autor;
    }
  
  
    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){

        this.autor = autor;

    }
    public String tipoPrestamo() {
    return "Préstamo por 15 días";
}

    public String mostrarDatos(){

        return super.mostrarDatos() + "Autor: " + autor;
    }
   
}
