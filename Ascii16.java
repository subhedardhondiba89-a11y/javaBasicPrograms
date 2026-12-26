import java.util.*;

public class Ascii16{
public static void main (String[] args){

 Scanner sc = new Scanner(System.in);
 System.out.println("Enter a character: ");
 
 char A =sc.next().charAt(0);
 
 int AciiValue= (int)A ;
 System.out.println("ASCII VALUE = "+ AciiValue);
 
 sc.close();
 }
 }
 