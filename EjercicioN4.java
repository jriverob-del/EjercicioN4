/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1;
import java.util.Scanner;

/**
 *
 * @author javie
 */
public class Actividad1 {

    public static void main(String[] args) {
        //EJERCICIO RESUELTO N4
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Ingrese edad de Juan: ");
        int edadJuan = scanner.nextInt();

        
        double edadAlberto = (2.0 / 3.0) * edadJuan;
        double edadAna = (4.0 / 3.0) * edadJuan;
        
        
        double edadMadre = edadJuan + edadAlberto + edadAna;

        
        System.out.println("La edad de Juan es: " + edadJuan);
        System.out.println("La edad de Alberto es: " + (int)edadAlberto);
        System.out.println("La edad de Ana es: " + (int)edadAna);
        System.out.println("La edad de la madre es: " + (int)edadMadre);

       
        scanner.close();
    }
}
