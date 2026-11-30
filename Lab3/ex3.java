package Lab3;
import java.util.Scanner;
public class ex3 {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
int num , num1 , num2 , num3 , num4;

System.out.print("Enter Number : ");
num = scan.nextInt();

num1 = num / 1000 ;
num2 = num / 100 % 10 ;
num3 = num / 10 % 10 ;
num4 = num % 10 ;
 
System.out.print (num1+"   "+num2+"   "+num3+"   "+num4);

}
}