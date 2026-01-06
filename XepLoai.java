package xeploai;

import java.util.Scanner;

public class XepLoai {

    public static void main(String[] args) {
        Scanner bp = new Scanner(System.in);
        Double diem;
        System.out.println("Nhap Diem vao dey:");
        diem = bp.nextDouble();
        if (diem < 0 || diem > 10) {
            System.out.println("Diem chi nhap tu 0 - 10 vui long nhap lai");
        } else {
            if (diem >= 0 && diem < 5) {
                System.out.println("Loai Yeu :((");
            } else {
                if (diem >= 5 && diem < 7) {
                    System.out.println("Loai Trung Binh :v");
                } else {
                    if (diem >= 7 && diem < 9) {
                        System.out.println("Loai Kha^^");
                    } else if (diem >= 9) {
                        System.out.println("Loai Gioi :3");
                    }
                }
            }

        }
    }
}
