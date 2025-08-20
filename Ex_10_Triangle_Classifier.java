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
public class Ex_10_Triangle_Classifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("+ Enter side A: ");
        double a = sc.nextDouble();
        
        System.out.println("+ Enter side B: ");
        double b = sc.nextDouble();
        
        System.out.println("+ Enter side C: ");
        double c = sc.nextDouble();
        
        if (a + b >= c && a + c >= b && b + c >= a){
            if (a == b && b == c){
                System.out.println("-> This is an Equilateral Triangle! ");
            } else if (a == b || b == c || a == c){
                System.out.println("-> this is an Isosceles Triangle! ");
            } else {
                System.out.println("-> this is a Scalene Triangle! ");
            } 
        } else {
            System.out.println("-> These sides cannot form a Triangle! ");
        }
    }
}
