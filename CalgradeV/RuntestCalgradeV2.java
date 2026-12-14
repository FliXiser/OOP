package CalgradeV;

import java.util.Scanner;

public class RuntestCalgradeV2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalGradeV2 std = new CalGradeV2();
        System.out.print("Enter ID : ");
        std.setStdId(scanner.next());
        scanner.close();
    }
}
