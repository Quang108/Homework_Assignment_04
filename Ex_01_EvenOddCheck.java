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
public class Ex_01_EvenOddCheck {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("- Enter an integer number: ");
        int n = sc.nextInt();
        
        if (n % 2 == 0){
            System.out.println("-> " + n + " is an Even number!");
        } else {
            System.out.println("-> " + n + " is an Odd number!");
        }
    }
}
