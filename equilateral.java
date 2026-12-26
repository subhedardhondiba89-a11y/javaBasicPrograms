import java.util.*;
public class equilateral {
public static void main(String [] args){
Scanner sc = new Scanner (System.in);

int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();


if (a <=0 || b <=0 || c <=0 ){
System.out.println("Invalid traingle");
}
else if (a==b && b == c ){
System.out.println ("equilateral");
}
else if (a==b || b==c || a == c ){
System.out.println("Isosclaces");
}
else {
System.out.println("Scalane");
}
}
}
