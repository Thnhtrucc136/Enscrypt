import java.util.*;

public class RFCDecrypt {
    static String decrypt(String cipher, int key) {
        if (key <= 1) return cipher;

        int n = cipher.length();
        char[][] rail = new char[key][n];
        for (int i = 0; i < key; i++)
            Arrays.fill(rail[i], '\0');

        int row = 0, dir = 1;
        for (int col = 0; col < n; col++) {
            rail[row][col] = '*';
            if (row == 0) dir = 1;
            else if (row == key - 1) dir = -1;
            row += dir;
        }

        int idx = 0;
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < n; j++) {
                if (rail[i][j] == '*' && idx < n)
                    rail[i][j] = cipher.charAt(idx++);
            }
        }

        StringBuilder plain = new StringBuilder();
        row = 0;
        dir = 1;
        for (int col = 0; col < n; col++) {
            plain.append(rail[row][col]);
            if (row == 0) dir = 1;
            else if (row == key - 1) dir = -1;
            row += dir;
        }

        return plain.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String C = sc.nextLine();
        int K = sc.nextInt();
        System.out.println(decrypt(C, K));
    }
}
