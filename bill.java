import java.util.*;
public class bill{
public static void main(String [] ags ){

Scanner sc= new Scanner (System.in);

int units=sc.nextInt();

double bill=0;
double surcharge;
double totalbill;

if (units <= 50){
bill = units * 0.50;
}
else if ( units <=100 ){
bill = units * 0.50 + (units - 50 ) * 0.75;

}
else if (units <= 250) {
            bill = (50 * 0.50) +
                   (100 * 0.75) +
                   (units - 150) * 1.20;

}

 else {
         bill = (50 * 0.50) +
          (100 * 0.75) +
           (100 * 1.20) +
             (units - 250) * 1.50;
        }

surcharge = bill * 0.20;
        totalbill = bill + surcharge;

        System.out.println("Electricity Bill: Rs. " + bill);
        System.out.println("Surcharge: Rs. " + surcharge);
        System.out.printf("Total Bill: Rs. %.2f", + totalbill);
}
}
