import java.util.*;
public class DaysCovert18 {
public static void main (String [] args ){

Scanner sc =new Scanner (System.in);

System.out.print("Enter Days : " );

int days = sc.nextInt();

int year = days / 365 ;
int remainingdays= days% 365;
int Months = remainingdays / 30 ;
int weeks= remainingdays / 7 ;

System.out.println ("Year = " + year );
System.out.println ("Months = " + Months ) ;
System.out.println ("Weeks = " + weeks );
}
}
