import java.util.Scanner;
public class Ceasar {
    public  static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao M: ");
//        Nhap ma ro M
        String M = scanner.nextLine();
        System.out.println("Nhap ngay sinh: ");
        byte day = scanner.nextByte();
        System.out.println("Nhap thang sinh: ");
        byte month = scanner.nextByte();
//        Tinh khoa K dua tren ngay thang
        int K = (day + month) % 26 + 1;
//        Tao Cipher
        StringBuilder C = new StringBuilder();
//        Vong lap Ma hoa thuat toan ceaser
        for (int i = 0; i < M.length(); i++) {
//            Pi = M[i]
            char Pi = M.charAt(i);
            char Ci;
//            Dieu kien neu la chu so
            if(Pi >= '0' && Pi <= '9') Ci = (char) ((Pi - '0' + K) % 26 + 'A');
            else
                //Ci = (Pi + K) mod 26
//            *Chu y: Vi theo cong thuc A = 0 nhung ma trong ngon ngu lap trinh ASCII
//            A Khong phai bat dau tu 0 nen truoc khi tinh phai tru ra tinh xong se cong lai
                 Ci = (char) ((Pi - 'A' + K) % 26 + 'A');
            C.append(Ci);
        }
        System.out.println("Ban ma C: " + C.toString());
        scanner.close();
    }
}
