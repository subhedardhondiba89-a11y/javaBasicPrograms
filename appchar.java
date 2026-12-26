import java.util.*;
public class appchar{
public static void main(String [] args ){

Scanner sc = new Scanner(System.in);

char ch = sc.nextLine().charAt(0);
System.out.println("Before conversio " + ch );
if (ch >=65 && ch <=90 ){
int lastAscii=(int) ch +32 ;
 ch=(char) lastAscii;
 }
 else{
 int uAscii =(int) ch -32 ;
 ch = (char) uAscii;
 }
 System.out.println("After conversion " + ch );
 }
 }
 
 