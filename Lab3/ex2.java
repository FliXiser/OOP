package Lab3;
import java.util.Scanner;
public class ex2 {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
final int Principal;
int Interate, money;

System.out.print("Enter Principal : ");
Principal = scan.nextInt();

System.out.print("Enter Interate : ");
Interate = scan.nextInt();

money = (Principal * Interate / 100 + Principal) ;
System.out.println("1st year : " + money);

money = ((money * Interate / 100  ) + money) ;
System.out.println("2nd year : " + money);

money = ((money * Interate / 100  ) + money) ;
System.out.println("3rd year : " + money);

money = ((money * Interate / 100  ) + money) ;
System.out.println("4th year : " + money);

money = ((money * Interate / 100  ) + money) ;
System.out.println("5th year : " + money);
}
}