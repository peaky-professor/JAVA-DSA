 import java.util.Scanner;
public class checkingmagnitude {
    public static void main (String args[])
    {
    Scanner sc = new Scanner (System.in);
int a;
 System.out.println("Please enter your number"); 
 a = sc.nextInt();
if (a>69||a<-69) {
    System.out.println("This number is greater than 69");
}
else {
    System.out.println("This number is less than 69");
}
sc.close();
    }
}
