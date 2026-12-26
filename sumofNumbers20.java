import java.util.*;

public class sumofNumbers20{
public static void main (String[] args ){

Scanner sc = new Scanner (System.in);

System.out.println("Enter a Number " );


int num = sc.nextInt();

int sum = 0;

while(num > 0 ){

int lastdigit = num %10 ;
sum += lastdigit;

num = num /10;
}

System.out.println("Sum of numbers = " + sum );


}
}
