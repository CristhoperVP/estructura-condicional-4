package ejercicio.n2.trabajo.pkg4;

import java.util.Scanner;

public class EjercicioN2Trabajo4 {

    public static void main(String[] args) {
    
            Scanner entrada = new
Scanner (System.in);
            
            System.out.println("ingrese la temperatura:");
            
            double temperatura = 
entrada.nextDouble();
            
            if (temperatura > 30){
            System.out.println("la temperatura es alta");
            
            }else{
                System.out.println("la temperatura no es alta");
            }
            
        }
    
}
