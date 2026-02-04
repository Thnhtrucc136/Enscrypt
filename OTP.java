import java.util.*;

public class OTP {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap M: ");
        String M = normalize(sc.nextLine());

        System.out.print("Nhap K: ");
        String K = normalize(sc.nextLine());

        if (K.length() < M.length()) {
            System.out.println("Khoa phai dai hon hoac bang M");
            return;
        }

        StringBuilder C = new StringBuilder();

        for (int i = 0; i < M.length(); i++) {
            int Pi = M.charAt(i) - 'A';
            int Ki = K.charAt(i) - 'A';
            int Ci = (Pi + Ki) % 26;
            C.append((char) ('A' + Ci));
        }

        System.out.println("M sau chuan hoa: " + M);
        System.out.println("Cipher: " + C);
    }
}
