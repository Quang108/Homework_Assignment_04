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
public class Ex_05_DayOfWeek {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("-> Enter Day of the week (2-8): ");
        int day = sc.nextInt();
        switch(day){
            case 2: System.out.println("-> Monday! "); break;
            case 3: System.out.println("-> Tuesday! "); break;
            case 4: System.out.println("-> Wednesday! "); break;
            case 5: System.out.println("-> Thursday! "); break;
            case 6: System.out.println("-> Friday! "); break;
            case 7: System.out.println("-> Saturday! "); break;
            case 8: System.out.println("-> Sunday! "); break;
            default: System.out.println("-> INVALID!!");
        }
    }
}
