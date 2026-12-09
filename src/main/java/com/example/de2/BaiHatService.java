package com.example.de2;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsbh = new ArrayList<>();

    public boolean themBaiHat(BaiHat bh){
        //cac truong k de trong
        if (bh == null ){
            throw new IllegalArgumentException("Cac doi tuong bai hat k de trong");
        }

        //validate
        if (bh.getMa() == null || bh.getMa().trim().isEmpty()
        || bh.getTen() == null  || bh.getTen().trim().isEmpty()
        || bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()
        || bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong k dc de trong");
        }
        //thoi luong 2.50 - > 7.00
        if (bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f){
            throw new IllegalArgumentException("Thoi luong nam trg khoang 2.50 - 7.00");
        }
        dsbh.add(bh);
        return true;
    }
}
