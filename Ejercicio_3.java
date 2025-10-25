/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_3;
import java.util.Scanner;
/**
 *
 * @author PC
 */
public class Ejercicio_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Cuantos libros desea registrar?: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        
        Libro[] libros = new Libro[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("====DATOS DEL LIBRO " + (i+1) + "====");
            System.out.print("Ingrese el nombre del libro " + (i+1) + ": ");
            String libro = sc.nextLine();
            
            System.out.print("Ingrese el nombre del autor del libro " + (i+1) + ": ");
            String autor = sc.nextLine();
            
            System.out.print("Ingrese el numero de paginas del libro " + (i+1) + ": ");
            int num_pag = sc.nextInt();
            sc.nextLine(); 
            
            System.out.print("Ingrese el estado actual del libro " + (i+1) + " -disponible, prestado o extraviado-: ");
            String estado = sc.nextLine();
            
            libros[i] = new Libro(libro, autor, num_pag, estado);
        }
        
        boolean Continuar = true; 
        
        do{
        System.out.println("Con que libro desea trabajar: del 1 al " + n);
        int numlibro = sc.nextInt();
        
        System.out.println("\n=== MENÚ DE OPCIONES ===");
        System.out.println("1. Prestar libro");
        System.out.println("2. Devolver libro");
        System.out.println("3. Mostrar informacion del libro");
        int opcion = sc.nextInt();
        
        switch(opcion){
            case 1:
                libros[numlibro-1].prestar();
                break;
            case 2:
                libros[numlibro-1].devolver();
                break;
            case 3:
                libros[numlibro-1].mostrarInfo();
                break;
        }
        System.out.print("Desea averiguar hacerca de otro libro si/no?: ");
        sc.nextLine();
        String decision = sc.nextLine();
            
        if (decision.equals("no")) {
        Continuar = false;}
        
        }while(Continuar == true); 
        
        sc.close();
    }     
}