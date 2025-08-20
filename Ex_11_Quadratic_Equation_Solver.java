/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Assignment_04;

/**
 *
 * @author Administrator
 */
import java.util.Scanner;
public class Ex_11_Quadratic_Equation_Solver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("- Enter ax^2 + bx + c: ");
        System.out.println("+ Enter value a: ");
        double a = sc.nextDouble();
        System.out.println("+ Enter value b: ");
        double b = sc.nextDouble();
        System.out.println("+ Enter value c: ");
        double c = sc.nextDouble();
        
        double delta,x1,x2;
        delta = (b*b) - 4 * a * c;
        
        if (delta < 0){
            System.out.println("-> The question has no real roots: ");
        } else if (delta == 0){
            System.out.println("-> The question has a double root x1 = x2 = -b/2a" + ((-b)/2*a));
        } else {
            System.out.println("-> The equation has two real roots: ");
            x1 = ((-b + Math.sqrt(delta))/(2*a));
            x2 = ((-b - Math.sqrt(delta))/(2*a));
            System.out.println("-> Value of X1: " + x1);
            System.out.println("-> Value of X2: " + x2);
        }
        
    }
}
