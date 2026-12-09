package com.example.de3;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();
    public boolean themSp(SanPham sp){
        //kiem tra doi tuong null
        if (sp == null){
            throw new IllegalArgumentException("Doi tuong k dc null");
        }
        //kiem tra ma trong
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma ko dc de trong");
        }
        //kiem tra so luong
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200) {
            throw new IllegalArgumentException("So luogn nam trong khoang 1 - 200");
        }
        //validate
        for (SanPham item : dsSanPham){
            if (item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma Da Ton Tai" + sp.getMa());
            }
        }
        dsSanPham.add(sp);
        return true;
    }
}
