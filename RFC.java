import java.util.*;

public class RFC {

    static String encrypt(String text, int key) {
        if (key <= 1) return text;

        char[][] rail = new char[key][text.length()];
        for (char[] row : rail)
            Arrays.fill(row, '\n');

        int dir = 1;
        int row = 0, col = 0;

        for (char c : text.toCharArray()) {
            rail[row][col++] = c;
            if (row == 0)
                dir = 1;
            else if (row == key - 1)
                dir = -1;
            row += dir;
        }

        StringBuilder cipher = new StringBuilder();
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {
                if (rail[i][j] != '\n')
                    cipher.append(rail[i][j]);
            }
        }
        return cipher.toString();
    }

    static String decrypt(String cipher, int key) {
        if (key <= 1) return cipher;

        char[][] rail = new char[key][cipher.length()];
        for (char[] row : rail)
            Arrays.fill(row, '\n');

        int dir = 1;
        int row = 0, col = 0;

        for (int i = 0; i < cipher.length(); i++) {
            rail[row][col++] = '*';
            if (row == 0)
                dir = 1;
            else if (row == key - 1)
                dir = -1;
            row += dir;
        }

        int index = 0;
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < cipher.length(); j++) {
                if (rail[i][j] == '*' && index < cipher.length())
                    rail[i][j] = cipher.charAt(index++);
            }
        }

        StringBuilder plain = new StringBuilder();
        dir = 1;
        row = 0;
        col = 0;

        for (int i = 0; i < cipher.length(); i++) {
            plain.append(rail[row][col++]);
            if (row == 0)
                dir = 1;
            else if (row == key - 1)
                dir = -1;
            row += dir;
        }

        return plain.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String text = sc.nextLine();

        System.out.print("Nhap khoa K: ");
        int key = sc.nextInt();

        String cipher = encrypt(text, key);
        System.out.println("Cipher: " + cipher);

        String plain = decrypt(cipher, key);
        System.out.println("Decrypt: " + plain);
    }
}
