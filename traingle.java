import java.util.*;
public class traingle{
public static void main (String [] args){
Scanner sc = new Scanner (System.in);

double a= sc.nextDouble();
double b= sc.nextDouble();
double c= sc.nextDouble();

if(a>0 && b>0 && c>0 && a+b>c && b+c>a && a+c>b ){
System.out.println("Traingle is equilateral");
}
else{
System.out.println("Traingle is not euilateral");

}
}
}

