package com.example.de1;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> ds = new ArrayList<>();

    private boolean rong(String s) {
        return s == null || s.trim().isEmpty();
    }

    public void them(SinhVien sv) {
        if (sv == null
                || rong(sv.getMaSV())
                || rong(sv.getTenSV())
                || rong(sv.getChuyenNganh()))
            throw new IllegalArgumentException("Khong duoc de trong");
        ds.add(sv);
    }

    public boolean suaSV(String id, float diemMoi) {
        if (rong(id))
            throw new IllegalArgumentException("ID khong duoc de trong");
        if (diemMoi < 0 || diemMoi > 10)
            throw new IllegalArgumentException("Diem phai nam trong 0.0 - 10.0");
        for (SinhVien sv : ds) {
            if (sv.getMaSV().equals(id)) {
                sv.setDiemTrungBinh(diemMoi);
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay sinh vien");
    }
}
