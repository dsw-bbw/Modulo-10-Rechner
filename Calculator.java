import java.util.Scanner;

public class Calculator {
    public static String startCalculator(Scanner sc) {
        System.out.println("Gib eine ISBN-Zahl ein!");
        System.out.println("Die Prüfziffer soll dabei als 'x' dargestellt werden.");
        try {
            ISBNNumber isbn = new ISBNNumber(sc.nextLine());
            return "Die Prüfziffer für die Zahl " + isbn.ISBN + " ist: " + calculateCheckDigit(isbn);
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    private static int calculateCheckDigit(ISBNNumber ISBN) {
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(ISBN.get(i));
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        return (10 - sum % 10) % 10;
    }
}
