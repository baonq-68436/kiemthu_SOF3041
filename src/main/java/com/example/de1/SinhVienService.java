package com.example.de1;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> ds = new ArrayList<>();

    private boolean rong(String s) {
        return s == null || s.trim().isEmpty();
    }

    private void validate(SinhVien sv) {
        if (sv == null
                || rong(sv.getMaSV())
                || rong(sv.getTenSV())
                || rong(sv.getChuyenNganh()))
            throw new IllegalArgumentException("Khong duoc de trong");
        if (sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10)
            throw new IllegalArgumentException("Diem phai nam trong 0.0 - 10.0");
    }

    public void them(SinhVien sv) {
        validate(sv);
        ds.add(sv);
    }

    public boolean suaSV(String id, SinhVien svMoi) {
        if (rong(id))
            throw new IllegalArgumentException("ID khong duoc de trong");
        validate(svMoi);
        for (SinhVien sv : ds) {
            if (sv.getMaSV().equals(id)) {
                sv.setMaSV(svMoi.getMaSV());
                sv.setTenSV(svMoi.getTenSV());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay sinh vien");
    }
}
