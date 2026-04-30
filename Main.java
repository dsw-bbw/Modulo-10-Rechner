import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println(Calculator.startCalculator(sc));
            System.out.println("Noch eine Nummer? Dann gib y ein.");
        } while (sc.nextLine().equals("y"));
        sc.close();
    }
}