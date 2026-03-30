/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumativa1;
import java.util.Scanner;
/**
 *
 * @author carlosfelipe08
 */
public class Sumativa1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la temperatura: ");
        int temperatura = scanner.nextInt();
        
        int botellas = 0;
        
        if (temperatura <= 10) {
            System.out.println("Hace frio");
            botellas = 2;
        } else if (temperatura >= 11 && temperatura <= 25) {
            System.out.println("Clima templado");
            botellas = 4;
        } else if (temperatura >= 26 && temperatura <= 40) {
            System.out.println("Hace calor");
            botellas = 6;
        } else if (temperatura >40) {
            System.out.println("Calor extremo");
            botellas = 8;
        }
         else {
            System.out.println("Temperatura invalida");
            
        }
        double acumulado = 0;
        System.out.println("Monitoreo del consumo");
        
        for (int i = 0; i < botellas; i++) {
            acumulado += 0.5;
            System.out.println("Toma tu " + (i+1) +  "º botella de agua de 500CC para no deshidratarte, acumulado = " + acumulado + " litros" );
        }
            System.out.println("Consumo total de agua al final del día: " + acumulado +  " litros.");
            scanner.close();
       
    }
    
}
