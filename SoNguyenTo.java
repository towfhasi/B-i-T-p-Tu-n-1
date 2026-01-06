package songuyento;
import java.util.Scanner;

public class SoNguyenTo 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Nhap n de kiem tra co phai so nguyen to khong:");
        int n;
        n = scanner.nextInt();
        if (n<2)
        {
            System.out.print("Khong phai so nguyen to");
        }
        else
        {
            boolean laSoNguyenTo = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if(n%i==0){
                    laSoNguyenTo=false;
                    break;
                }
            }    
            if (laSoNguyenTo) {
                System.out.println(n + " la so nguyen to");
            } else {
                System.out.println(n + " khong phai so nguyen to");
            }
        
        }
    
    }
}