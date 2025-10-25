/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_1;
import java.util.Scanner;
/**
 *
 * @author labesp
 */
public class Ejercicio_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese su apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Ingrese su tipo de cuenta: ");
        String tipo_cuenta = sc.nextLine();
        System.out.print("Ingrese su saldo actual: ");
        double saldo = sc.nextDouble();
        
        CuentaBancaria cb = new CuentaBancaria(nombre, apellido, tipo_cuenta, saldo);
        boolean continuar = true;
        while(continuar){
            System.out.println("_______________________________");
            System.out.println("Selecione el proceso bancario: ");
            System.out.println("1: Mostrar cuenta bancaria.");
            System.out.println("2: Depositar dinero.");
            System.out.println("3: Retirar dinero");
            System.out.println("4: Salir");
            int op = sc.nextInt();
            switch(op){
                case 1:
                   System.out.println("_______________________________");
                   cb.mostrarSaldo();
                   break;
                case 2:
                    System.out.println("_______________________________");
                    System.out.print("Cuanto dinero desea depositar: ");
                    double deposito = sc.nextDouble();
                    cb.despositar(deposito);
                    break;
                case 3:
                    System.out.println("_______________________________");
                    System.out.print("Cuanto dinero desea retirar: ");
                    double retiro = sc.nextDouble();
                    cb.retirar(retiro);
                    break;
                case 4:
                    continuar = false;
                    break;
                
            }
        }
        sc.close();
    }   
}
