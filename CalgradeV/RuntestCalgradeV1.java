package CalgradeV;
import java.util.Scanner;
public class RuntestCalgradeV1 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int numarr = 5;
    CalgradeV1 std;
    std = new CalgradeV1();

    System.out.print("Enter student ID : ");
    std.setStdId(scanner.next());

    System.out.print("Enter student Name : ");
    std.setStdName(scanner.next());

    System.out.print("Enter student Score : ");
    std.setStdScore(scanner.nextDouble());
    std.calculateGrade5();
    std.printGrade();
    }
}
