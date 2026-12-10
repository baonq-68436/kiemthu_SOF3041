package com.example.de1;

public class KiemTraTuoi {
    public boolean kiemTra(int tuoi) {
        if (tuoi < 18 || tuoi > 60) {
            throw new IllegalArgumentException("Tuoi khong hop le, phai nam trong 18 - 60");
        }
        return true;
    }
}
