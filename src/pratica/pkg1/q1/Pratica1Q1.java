/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pratica.pkg1.q1;

import java.util.Scanner;

/**
 *
 * @author 1593655
 */
public class Pratica1Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        
        int a, b, soma;
        
        System.out.println("digite dois valores: ");
        a = entrada.nextInt();
        b = entrada.nextInt();

        soma = a + b;
        
        System.out.println("Soma de " + a + " + " + b + " = " + soma);

// TODO code application logic here
    }
    
}
