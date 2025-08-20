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
public class Ex_02_Age_Group {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("+ Enter Age: ");
        int age = sc.nextInt();
        
        if (age >= 0 && age <= 12){
            System.out.println("-> Child");
        } else if (age >= 13 && age <=19){
            System.out.println("-> Teenager");
        } else if (age >= 20 && age <= 59){
            System.out.println("-> Adult");
        } else {
            System.out.println("-> Senior");
        } 
    }
}
