package Lab3;
import java.util.Scanner;
public class ex1 {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
float C , F;

System.out.print("Enter celsius : ");
C = scan.nextFloat();
F = ((9.0f/5.0f)*C)+32;
System.out.print(C+" celsius  = 50 50"+F+" Fahrenheit");
}
}