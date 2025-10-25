/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_4;
import java.util.Scanner;
/**
 *
 * @author PC
 */
public class Ejercicio_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese el numero de empledos: ");
        int n = sc.nextInt();
        
        Empleado[] empleados = new Empleado[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("EMPLEADO " + (i+1));
            empleados[i]= new Empleado();
            empleados[i].ingresarDatos();

        }
        boolean continuar = true;
        while(continuar){
            System.out.println("=== MENÚ DE OPCIONES ===");
            System.out.println("1. Calcular Salario.");
            System.out.println("2. Mostrar datos.");
            System.out.println("3. Salir.");
            int op = sc.nextInt();
            switch(op){
                case 1:
                    System.out.println("¿De que empledo desea calcular el salartio?: 1 al " + n);
                    int empl = sc.nextInt();
                    System.out.println("___________________________________________________");
                    System.out.println("El salario total del empleado " + empl + " es de: $" + (empleados[(empl-1)].calcularSalarioTotal()));
                    break;
                    
                case 2:
                    System.out.println("¿De que empledo desea mostrar los datos?: 1 al " + n);
                    int emple = sc.nextInt();
                    System.out.println("___________________________________________________");
                    empleados[(emple-1)].mostrarDatos(emple);
                    break;
                    
                case 3:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } 
        sc.close();
    } 
}
