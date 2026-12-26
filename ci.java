import java.util.*;
public class ci {
public static void main (String [] args ) {
Scanner sc = new Scanner (System.in);

System.out.println("Enter principle");

double p = sc.nextDouble();

System.out.println("Enter rate " );
double r = sc.nextDouble();

System.out.println("Enter Time");
double t = sc.nextDouble();

   double amount =p * Math.pow((1+r / 10), t);
   
   double cii= amount - p ;
   
   System.out.println("Compund interest " + cii);
   }
   }
   