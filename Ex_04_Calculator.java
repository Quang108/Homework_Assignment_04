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
public class Ex_04_Calculator {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("+ First Number: ");
        int a = sc.nextInt();
        
        System.out.println("+ Second number: ");
        int b = sc.nextInt();
        sc.nextLine();
        
        System.out.println("+ Enter Operator: ");
        String s = sc.next();
        
        switch(s){
            case "+": System.out.println("-> " + a  +" + " + b + " = " + (a + b)); break;
            case "-": System.out.println("-> " + a  +" - " + b + " = " + (a - b)); break;
            case "*": System.out.println("-> " + a  +" * " + b + " = " + (a * b)); break;
            case "/": if (b != 0){
                
                System.out.println("-> " + a  +" / " + b + " = " + (a * 1.0 / b*1.0) );
            } else {
                System.out.println("-> b can not be divisible by 0"); 
            } break;
            case "%": System.out.println("-> " + a  +" % " + b + " = " + (a % b)); break;
            default: System.out.println("-> INVALID!!!");
            
        }
    }
}
