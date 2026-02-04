import java.util.*;

public class PlayFair {

    static char[][] matrix = new char[5][5];

    // Lưu vị trí chữ số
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

        System.out.println("Nhap chuoi M can ma hoa:");
        String message = scanner.nextLine().toUpperCase();

        key = preprocessKey(key);

        List<DigitPos> digitList = new ArrayList<>();
        String processedMessage = preprocessMessageKeepDigit(message, digitList);

        createMatrix(key);
        System.out.println("\nBang Playfair:");
        printMatrix();

        String cipherOnlyLetter = encrypt(processedMessage);
        String finalCipher = mergeDigit(cipherOnlyLetter, digitList);

        System.out.println("\nBan ma hoa Playfair (giu so): " + finalCipher);

        scanner.close();
    }

    // ===== XỬ LÝ KHÓA =====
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

    // ===== XỬ LÝ BẢN RÕ (GIỮ NGUYÊN SỐ) =====
    static String preprocessMessageKeepDigit(String msg, List<DigitPos> digitList) {
        StringBuilder letters = new StringBuilder();

        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);

            if (Character.isDigit(c)) {
                digitList.add(new DigitPos(i, c)); // lưu vị trí số
            } else if (c >= 'A' && c <= 'Z') {
                if (c == 'J') c = 'I';
                letters.append(c);
            }
        }

        // Chèn X nếu 2 ký tự trùng nhau
        for (int i = 0; i < letters.length() - 1; i += 2) {
            if (letters.charAt(i) == letters.charAt(i + 1)) {
                letters.insert(i + 1, 'X');
            }
        }

        // Nếu lẻ thì thêm X
        if (letters.length() % 2 != 0) {
            letters.append('X');
        }

        return letters.toString();
    }

    // ===== TẠO MA TRẬN PLAYFAIR =====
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

    // ===== IN MA TRẬN =====
    static void printMatrix() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ===== MÃ HÓA PLAYFAIR =====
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

    // ===== GHÉP SỐ TRỞ LẠI =====
    static String mergeDigit(String cipher, List<DigitPos> digitList) {
        StringBuilder result = new StringBuilder(cipher);

        for (DigitPos d : digitList) {
            result.insert(d.index, d.digit);
        }
        return result.toString();
    }

    // ===== TÌM VỊ TRÍ KÝ TỰ =====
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
