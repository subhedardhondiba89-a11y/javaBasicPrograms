import java.util.*;

public class Timeconverter17{

public static void main (String [] args ){

Scanner sc =new Scanner (System.in);
System.out.println("Enter Total Seconds ");


int TotalSec=sc.nextInt();


int hours = TotalSec / 3600;

int remainingSeconds = TotalSec % 3600 ;

int minutes = remainingSeconds / 60 ;

int seconds = remainingSeconds % 60;

System.out.println("Hours = " + hours );
System.out.println ("Minutes = " + minutes);
System.out.println("Seconds = " + seconds );


}
}
