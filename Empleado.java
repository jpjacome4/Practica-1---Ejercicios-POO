/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_4;
import java.util.Scanner;
/**
 *
 * @author PC
 */
public class Empleado {
    Scanner sc = new Scanner(System.in);
    
    String nombre;
    double salarioBase = 460; 
    int horasExtras;
    double salarioTotal;


    public void ingresarDatos(){
    //Permite asignar los valores de nombre, salario base y horas extras del empleado.
        System.out.print("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese sus horas extras: ");
        horasExtras = sc.nextInt();
    }
    
    public double calcularSalarioTotal(){
        /*Calcula el salario total sumando el salario base más el 
        valor de las horas extras (valor de las horas extras $10)*/
        
        salarioTotal = salarioBase + (horasExtras*10);
        return salarioTotal;
    }
    
    public void mostrarDatos(int empleado){
        System.out.println("====DATOS DEL EMPLEADO " + empleado + "======");
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Horas extras trabajadas: " + horasExtras);
        System.out.println("Salario con Horas Extras: " + calcularSalarioTotal());
    }
}
