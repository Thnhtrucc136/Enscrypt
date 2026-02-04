import java.util.*;

public class PlayFairD {

    static char[][] matrix = new char[5][5];

    static class DigitPos {
        int index;
        char digit;

        DigitPos(int index, char digit) {
            this.index = index;
            this.digit = digit;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap khoa K:");
        String key = scanner.nextLine().toUpperCase();

        key = preprocessKey(key);
        createMatrix(key);
        printMatrix();


            System.out.println("Nhap chuoi CIPHER:");
            String cipher = scanner.nextLine().toUpperCase();

            List<DigitPos> digitList = new ArrayList<>();
            String cipherOnlyLetter = preprocessMessageKeepDigit(cipher, digitList);

            String plain = decrypt(cipherOnlyLetter);
            String finalPlain = mergeDigit(plain, digitList);

            System.out.println("Plain: " + finalPlain);


        scanner.close();
    }

    static String preprocessKey(String key) {
        StringBuilder result = new StringBuilder();
        for (char c : key.toCharArray()) {
            if (c == 'J') c = 'I';
            if (c >= 'A' && c <= 'Z' && result.indexOf(String.valueOf(c)) == -1) {
                result.append(c);
            }
        }
        return result.toString();
    }

    static String preprocessMessageKeepDigit(String msg, List<DigitPos> digitList) {
        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);
            if (Character.isDigit(c)) {
                digitList.add(new DigitPos(i, c));
            } else if (c >= 'A' && c <= 'Z') {
                if (c == 'J') c = 'I';
                letters.append(c);
            }
        }
        for (int i = 0; i < letters.length() - 1; i += 2) {
            if (letters.charAt(i) == letters.charAt(i + 1)) {
                letters.insert(i + 1, 'X');
            }
        }
        if (letters.length() % 2 != 0) {
            letters.append('X');
        }
        return letters.toString();
    }

    static void createMatrix(String key) {
        boolean[] used = new boolean[26];
        used['J' - 'A'] = true;
        int row = 0, col = 0;
        for (char c : key.toCharArray()) {
            matrix[row][col++] = c;
            used[c - 'A'] = true;
            if (col == 5) {
                col = 0;
                row++;
            }
        }
        for (char c = 'A'; c <= 'Z'; c++) {
            if (!used[c - 'A']) {
                matrix[row][col++] = c;
                if (col == 5) {
                    col = 0;
                    row++;
                }
            }
        }
    }

    static void printMatrix() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static String encrypt(String msg) {
        StringBuilder cipher = new StringBuilder();
        for (int i = 0; i < msg.length(); i += 2) {
            char a = msg.charAt(i);
            char b = msg.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);
            if (posA[0] == posB[0]) {
                cipher.append(matrix[posA[0]][(posA[1] + 1) % 5]);
                cipher.append(matrix[posB[0]][(posB[1] + 1) % 5]);
            } else if (posA[1] == posB[1]) {
                cipher.append(matrix[(posA[0] + 1) % 5][posA[1]]);
                cipher.append(matrix[(posB[0] + 1) % 5][posB[1]]);
            } else {
                cipher.append(matrix[posA[0]][posB[1]]);
                cipher.append(matrix[posB[0]][posA[1]]);
            }
        }
        return cipher.toString();
    }

    static String decrypt(String cipher) {
        StringBuilder plain = new StringBuilder();
        for (int i = 0; i < cipher.length(); i += 2) {
            char a = cipher.charAt(i);
            char b = cipher.charAt(i + 1);
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);
            if (posA[0] == posB[0]) {
                plain.append(matrix[posA[0]][(posA[1] + 4) % 5]);
                plain.append(matrix[posB[0]][(posB[1] + 4) % 5]);
            } else if (posA[1] == posB[1]) {
                plain.append(matrix[(posA[0] + 4) % 5][posA[1]]);
                plain.append(matrix[(posB[0] + 4) % 5][posB[1]]);
            } else {
                plain.append(matrix[posA[0]][posB[1]]);
                plain.append(matrix[posB[0]][posA[1]]);
            }
        }
        return plain.toString();
    }

    static String mergeDigit(String text, List<DigitPos> digitList) {
        StringBuilder result = new StringBuilder(text);
        for (DigitPos d : digitList) {
            result.insert(d.index, d.digit);
        }
        return result.toString();
    }

    static int[] findPosition(char c) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrix[i][j] == c) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
}
