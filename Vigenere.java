import java.util.Scanner;

public class Vigenere {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap Ho:");
        String ho = scanner.nextLine().toUpperCase();

        System.out.println("Nhap Nam sinh:");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Nhap chuoi M can ma hoa:");
        String M = scanner.nextLine().toUpperCase();


        int yearPart = year % 100;
        String yearString = String.valueOf(yearPart);

        StringBuilder keyBuilder = new StringBuilder(ho);

        for (int i = 0; i < yearString.length(); i++) {
            char c = yearString.charAt(i);
            if (Character.isDigit(c)) {
                c = (char) ('A' + (c - '0'));
            }
            keyBuilder.append(c);
        }

        String K = "FBFHFBAJFEAHBFAHDKABF";
        System.out.println("Khoa K ban dau: " + K);

        StringBuilder processedM = new StringBuilder();
        for (int i = 0; i < M.length(); i++) {
            char c = M.charAt(i);
            if (Character.isDigit(c)) {
                c = (char) ('A' + (c - '0'));
            }
            if (c >= 'A' && c <= 'Z') {
                processedM.append(c);
            }
        }

        StringBuilder autoKey = new StringBuilder(K);
        autoKey.append(processedM);

        String K2 = autoKey.substring(0, processedM.length());
        System.out.println("Khoa tu dong K2: " + K2);

        StringBuilder C = new StringBuilder();

        for (int i = 0; i < processedM.length(); i++) {
            char Pi_Char = processedM.charAt(i);
            char Ki_Char = K2.charAt(i);

            int Pi = Pi_Char - 'A';
            int Ki = Ki_Char - 'A';

            int Ci_Val = (Pi + Ki) % 26;
            char Ci_Char = (char) ('A' + Ci_Val);

            C.append(Ci_Char);
        }

        System.out.println("Ban ma hoa Vigenere (Auto-key): " + C.toString());

        scanner.close();
    }
}
