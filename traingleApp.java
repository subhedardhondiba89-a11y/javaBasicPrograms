import java.util.*;
public class traingleApp{
public static void main(String [] args ){

Scanner sc = new Scanner(System.in);
System.out.println("Enter Three numbers ");
int a =sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();

if(a+b > c && a+c > b && b+c > a ){
System.out.println("It is a Traingle");
}
else {
	
System.out.println("It is not a traingle");
}
}
}
