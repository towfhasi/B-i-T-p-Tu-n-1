package tinhtong;
import java.util.Scanner;
public class TinhTong {
    public static void main(String[] args) {
      Scanner bp = new Scanner(System.in);
      int n;
      System.out.println("Nhap n:");
      n = bp.nextInt();
      int sum = 0;
      for ( int i=1; i<= n; i++)
      {
          sum = sum + i;
      }
     System.out.println("Tong cac so tu 1 den " + n + " la: " + sum);
    }
}
