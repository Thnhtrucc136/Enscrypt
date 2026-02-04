import java.util.*;

public class OTPD {

    static char digitToChar(char d) {
        return (char) ('A' + (d - '0'));
    }

    static String normalize(String s) {
        StringBuilder r = new StringBuilder();
        for (char c : s.toUpperCase().toCharArray()) {
            if (Character.isDigit(c)) {
                r.append(digitToChar(c));
            } else if (c >= 'A' && c <= 'Z') {
                r.append(c);
            }
        }
        return r.toString();
    }

    static String restoreDigit(String s) {
        StringBuilder r = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c >= 'A' && c <= 'J') {
                r.append(c - 'A'); // A→0, B→1 ...
            } else {
                r.append(c);
            }
        }
        return r.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap C (ban ma): ");
        String C = normalize(sc.nextLine());

        System.out.print("Nhap K: ");
        String K = normalize(sc.nextLine());

        if (K.length() < C.length()) {
            System.out.println("Khoa phai dai hon hoac bang C");
            return;
        }

        StringBuilder M = new StringBuilder();

        for (int i = 0; i < C.length(); i++) {
            int Ci = C.charAt(i) - 'A';
            int Ki = K.charAt(i) - 'A';
            int Pi = (Ci - Ki + 26) % 26;
            M.append((char) ('A' + Pi));
        }
        for (int i = M.length() - 4; i < M.length(); i++) {
            char m = M.charAt(i);
            char so = (char) (m - 'A' + '0');
            M.setCharAt(i, so);
        }
        System.out.println("M giai ma (chu): " + M);
    }
}
