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
public class Ex_09_Absolute_Value {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("+ Enter a Value!: ");
        double n = sc.nextDouble();
        
        System.out.println("-> The absolute value is: " + ((n < 0)? (-1)*n : n));
    }
}
