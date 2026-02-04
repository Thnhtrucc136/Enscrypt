import java.util.Scanner;

public class MCPD {
    public  static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap Ten: ");
        String name = scanner.nextLine();

        System.out.println("Nhap ngay sinh: ");
        byte day = scanner.nextByte();
        System.out.println("Nhap thang sinh: ");
        byte month = scanner.nextByte();

        scanner.nextLine();

//        Nhap cipher C
        System.out.println("Nhap C: ");
        String Cipher = scanner.nextLine();

        String rawString = (name + day + month).toUpperCase();

        StringBuilder cipherKey = new StringBuilder();

        for (int i = 0; i < rawString.length(); i++)
        {
            char c = rawString.charAt(i);
            if (Character.isDigit(c))
            {
                c = (char)('A' + c - '0');
            }
            if(c >= 'A' && c <= 'Z'){
                if(cipherKey.indexOf(String.valueOf(c)) == -1)
                {
                    cipherKey.append(c);
                }
            }

        }

        for(char c = 'Z'; c >= 'A'; c--)
        {
            if(cipherKey.indexOf(String.valueOf(c)) == -1)
            {
                cipherKey.append(c);
            }
        }

        System.out.println("Cipher key" + cipherKey);

        StringBuilder M = new StringBuilder();
        for (int i = 0; i < Cipher.length(); i++)
        {
            char Ci = Cipher.charAt(i);

            if(Ci >= '0' && Ci <= '9')
            {
                M.append(Ci);
            }
            if(Ci >= 'A' && Ci <= 'Z')
            {
                int index = cipherKey.indexOf(String.valueOf(Ci));
                char Pi = (char) (index + 'A');
                M.append(Pi);
            }
        }

        System.out.println("Ban giai ma: " + M.toString());

        scanner.close();
    }
}
