import java.util.*;
public class simple{
public static void main(String [] args){
Scanner sc = new Scanner (System.in);

double p = sc.nextDouble();
double r= sc.nextDouble ();
double i= sc.nextDouble ();

double ci = (p*r*i)/100;
System.out.println("Compund Interest"  + ci );
}
}
