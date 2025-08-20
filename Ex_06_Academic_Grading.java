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
public class Ex_06_Academic_Grading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-> Enter your Score: ");
        double p = sc.nextDouble();
        
        if (p >= 9 && p <= 10){
            System.out.println("-> Excellent!!");
        } else if (p >= 8 && p <= 8.9){
            System.out.println("-> Good!!");
        } else if (p >= 6.5 && p <= 7.9){
            System.out.println("-> Fair!!");
        } else if (p >= 5 && p <= 6.4){
            System.out.println("-> Average!!");
        } else {
            System.out.println("-> Fail!!S");
        } 
    }
}
