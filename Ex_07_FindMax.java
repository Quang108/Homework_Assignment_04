/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Assignment_04;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class Ex_07_FindMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("+ Enter A: ");
        double a = sc.nextDouble();
        
        System.out.println("+ Enter B: ");
        double b = sc.nextDouble();
        
        System.out.println("+ Enter C: ");
        double c = sc.nextDouble();
        
        double max = a;
        if (b > max){
            max = b;
        } else if (c > max){
            max = c;
        } else {
            max = a;
        }
        System.out.println("-> The largerst number is: " + max);
    }
}
