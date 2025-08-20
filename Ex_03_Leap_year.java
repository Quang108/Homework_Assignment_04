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
public class Ex_03_Leap_year {
    
    public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
        System.out.println("+ Enter year: ");
        int year  = sc.nextInt();
       
        if ((year % 4 ==0 && year % 100 !=0) || year % 400 == 0 ) {
            System.out.println("-> " + year + " is a leap year!");
        } else {
            System.out.println("-> " + year + " is not a leap year!");
        }
    }
}
