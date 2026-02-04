import java.util.Scanner;

public class VigenereDecrypt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap chuoi C can giai ma:");
        String C = scanner.nextLine().toUpperCase();

        String K = "PHANFPHANFPHANFPHANF";
        System.out.println("Khoa K ban dau: " + K);

        StringBuilder processedC = new StringBuilder();
        for (int i = 0; i < C.length(); i++) {
            char c = C.charAt(i);
            if (Character.isDigit(c)) {
                c = (char) ('A' + (c - '0'));
            }
            if (c >= 'A' && c <= 'Z') {
                processedC.append(c);
            }
        }

        StringBuilder P = new StringBuilder();
        StringBuilder autoKey = new StringBuilder(K);

        for (int i = 0; i < processedC.length(); i++) {
            char Ci_Char = processedC.charAt(i);
            char Ki_Char = autoKey.charAt(i);

            int Ci = Ci_Char - 'A';
            int Ki = Ki_Char - 'A';

            int Pi_Val = (Ci - Ki + 26) % 26;
            char Pi_Char = (char) ('A' + Pi_Val);

            P.append(Pi_Char);
            autoKey.append(Pi_Char); // thêm plaintext vào khóa
        }
        for (int i = P.length() - 4; i < P.length(); i++) {
            char p = P.charAt(i);
            char so = (char) (p - 'A' + '0');
            P.setCharAt(i, so);
        }

        System.out.println("Ban giai ma Vigenere (Auto-key): " + P.toString());

        scanner.close();
    }
}
