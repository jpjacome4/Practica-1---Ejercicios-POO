/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_2;
import java.util.Scanner;
/**
 *
 * @author labesp
 */
public class Ejercicio_2 {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("========REVISION VEHICULAR=========");
        System.out.print("Cuantos vehiculos desea registrar: ");
        int num_veh = sc.nextInt();
        sc.nextLine();
        Vehiculo[] Vehiculos = new Vehiculo[num_veh];
        for(int i = 0; i<num_veh; i++){
            System.out.println("====DATOS DEL Vehiculo " + (i+1) + "====");
            System.out.print("Ingrese la marca del Vehiculo " + (i+1) + ": ");
            String marca = sc.nextLine();
            
            System.out.print("Ingrese el modelo del auto " + (i+1) + ": ");
            String modelo = sc.nextLine();
       
            System.out.println("Ingrese el estado actual del Vehiculo " + (i+1) );
            System.out.println("  1: nuevo.");
            System.out.println("  2: semi nuevo.");
            System.out.println("  3: usado bueno.");
            System.out.println("  4: regular.");
            System.out.println("  5: usado malo.");
            System.out.println("  6: descontinuado");
            int est = sc.nextInt();
            sc.nextLine();
            String estado = " ";
            switch(est){
                case 1: 
                    estado = "nuevo";
                    break;
                case 2: 
                    estado = "semi nuevo";
                    break;
                case 3: 
                    estado = "usado bueno";
                    break;
                case 4: 
                    estado = "regular";
                    break;
                case 5: 
                    estado = "usado malo";
                    break;
                case 6:
                    estado = "descontinuado";
                    break;
            }
            
            System.out.print("Ingrese el año del vehiculo " + (i+1) + ": ");
            int año = sc.nextInt();
            sc.nextLine();
            
            Vehiculos[i] = new Vehiculo(marca, modelo, estado,año);
        }
        
        boolean continuar = true;
        while(continuar){
            System.out.println("___________________________________________________");
            System.out.println("Con que vehiculo desea trabajar: del 1 al " + num_veh);
            int num_v = sc.nextInt();
            sc.nextLine();
            System.out.println("=== MENÚ DE OPCIONES ===");
            System.out.println("1. Revision vehicular");
            System.out.println("2. matricular");
            System.out.println("3. Mostrar informacion del Vehiculo");
            System.out.println("4. Salir.");
            int opcion = sc.nextInt();
        
            switch(opcion){
                case 1:
                    Vehiculos[num_v-1].revisionVehicular();
                    break;
                case 2:
                    Vehiculos[num_v-1].matricular();
                    break;
                case 3:
                    Vehiculos[num_v-1].mostraDatos();
                    break;
                case 4:
                    continuar = false;
            }
        } 
        sc.close();
    }
}
    
