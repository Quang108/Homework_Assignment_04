package Assignment_04;
import java.util.Scanner;

public class Ex_08_Quadrant {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("- Enter X: ");
        double x = sc.nextDouble();
        System.out.println("+ Enter Y: ");
        double y = sc.nextDouble();
        System.out.println("-> The point is in the " + quadrant(x,y) + " quadran!");
        }
    public static String quadrant(double x,double y){
        if (x > 0 && y > 0){
            return "1th";
        } else if ( x <  0 && y > 0){
            return "2nd";
        } else if (x < 0 && y < 0){
            return "3th";
        } else if ( x > 0 && y < 0 ) {
            return "4th"; 
        } else { 
            return " on an axis!!!";
    }
}
    }
    
