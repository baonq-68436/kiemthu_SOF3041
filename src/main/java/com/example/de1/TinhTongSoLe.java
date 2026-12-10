package com.example.de1;

public class TinhTongSoLe {
    public int tinhTong(int a, int b) {
        if (a < 1 || b > 500 || a > b) {
            throw new IllegalArgumentException("Khoang hop le la 1 - 500");
        }
        int tong = 0;
        for (int i = a; i <= b; i++) {
            if (i % 2 != 0) {
                tong += i;
            }
        }
        return tong;
    }
}
