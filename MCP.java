import javax.management.StringValueExp;
import java.util.Scanner;

public class MCP {
    public  static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap Ten: ");
        String name = scanner.nextLine();

        System.out.println("Nhap ngay sinh: ");
        byte day = scanner.nextByte();
        System.out.println("Nhap thang sinh: ");
        byte month = scanner.nextByte();

        scanner.nextLine();

//        Nhap ma ro M
        System.out.println("Nhap M: ");
        String M = scanner.nextLine();

        String rawString = (name + day + month).toUpperCase();

        StringBuilder cipherKey = new StringBuilder("FHWYKLVMK");

//        for (int i = 0; i < rawString.length(); i++)
//        {
//            char c = rawString.charAt(i);
//            if (Character.isDigit(c))
//            {
//                c = (char)('A' + c - '0');
//            }
//            if(c >= 'A' && c <= 'Z'){
//                if(cipherKey.indexOf(String.valueOf(c)) == -1)
//                {
//                    cipherKey.append(c);
//                }
//            }
//
//        }
//
//
//        for(char c = 'Z'; c >= 'A'; c--)
//        {
//            if(cipherKey.indexOf(String.valueOf(c)) == -1)
//            {
//                cipherKey.append(c);
//            }
//        }
//
//        System.out.println("Cipher key" + cipherKey);

        StringBuilder C = new StringBuilder();
        for (int i = 0; i < M.length(); i++)
        {
            char Pi = M.charAt(i);
            if(Character.isDigit(Pi))
            {
                Pi = (char)('A' + (Pi - '0'));
            }
            if(Pi >= 'A' && Pi <= 'Z')
            {
                int index = Pi - 'A';
                char Ci = cipherKey.charAt(index);
                C.append(Ci);
            }
        }

        System.out.println("Ban ma hoa: " + C.toString());

        scanner.close();
    }
}
