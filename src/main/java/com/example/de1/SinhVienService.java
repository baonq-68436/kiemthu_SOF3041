package com.example.de1;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> ds = new ArrayList<>();

    private boolean rong(String s) {
        return s == null || s.trim().isEmpty();
    }

    public void them(SinhVien sv) throws IllegalArgumentException {
        if (sv == null
                || rong(sv.getMaSV())
                || rong(sv.getTen())
                || rong(sv.getChuyenNganh()))
            throw new IllegalArgumentException("Khong duoc de trong");
        ds.add(sv);
    }

    public boolean suaSV(String id, float diemTrungBinhMoi) throws IllegalArgumentException {
        if (rong(id))
            throw new IllegalArgumentException("Khong duoc bo trong");
        if (diemTrungBinhMoi < 0 || diemTrungBinhMoi > 10)
            throw new IllegalArgumentException("Diem phai nam trong 0 - 10");
        for (SinhVien sv : ds) {
            if (sv.getMaSV().equals(id)) {
                sv.setDiemTrungBinh(diemTrungBinhMoi);
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay id");
    }
}
