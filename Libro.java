/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_3;

/**
 *
 * @author PC
 */
public class Libro {
    String titulo;
    String autor;
    int paginas;
    String estado;

    public Libro(String titulo, String autor, int paginas, String estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.estado = estado;
    }
    
    public void prestar(){
        // cambia el estado del libro a "prestado" solo si está "disponible"
        if(estado.equals("disponible")){
            estado = "prestado";
            System.out.println("El libro " + titulo + " ha sido prestado.");
        }else{
            System.out.println("El libro no esta disponible para ser prestado");
        }
    }
        
    public void devolver(){
        //devolver( ): cambia el estado del libro a "disponible" solo si estaba "prestado"
        if(estado.equals("prestado")){
            estado = "disponible";
            System.out.println("El libro " + titulo + " ha sido devuelto.");
        }else{
            System.out.println("El libro no esta disponible para ser devuelto.");
        }
    }
    
    public void mostrarInfo(){
        /*mostrarInfo( ): muestra por pantalla toda la información del libro (título, autor,
        páginas y estado actual)*/
        System.out.println("-----------------------------------------");
        System.out.println("El titulo del libro es: " + titulo);
        System.out.println("El autor del libro es: " + autor);
        System.out.println("Numero de paginas: " + paginas);
        System.out.println("El estado actual del libro es: " + estado);
        System.out.println("-----------------------------------------");
    }
}

