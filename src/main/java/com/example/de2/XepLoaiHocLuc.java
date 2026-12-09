package com.example.de2;

public class XepLoaiHocLuc {
    public String xepLoai(double diem){
        //kt ngoai le
        if (diem < 0.0 || diem > 10.0){
            throw new IllegalArgumentException("diem ph nam trg khoang 0 - 10");
        }
        if (diem >= 8.0){
            return "Xuat sac";
        }else if (diem >= 6.0){
            return "Gioi";
        } else if (diem >= 4.0) {
            return "Trung Binh";
        }else {
            return "Yeu";
        }
    }
}
