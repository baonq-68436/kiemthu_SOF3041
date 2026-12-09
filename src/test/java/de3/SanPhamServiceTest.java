package de3;

import com.example.de3.SanPham;
import com.example.de3.SanPhamService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SanPhamServiceTest {
    private SanPhamService service;
    @BeforeEach
    void setUp(){
        service = new SanPhamService();
    }
    //thoi luogn 1 , 2, 199, 200
    //khl 0, 201
    @Test
    public void HL_bien1(){
        SanPham sanPham = new SanPham("SP01", "Bao", 2, 200000, 1, "dz");
        assertTrue(service.themSp(sanPham));
    }
    @Test
    public void HL_bien2(){
        SanPham sanPham = new SanPham("SP02", "Bao", 2, 200000, 2, "dz");
        assertTrue(service.themSp(sanPham));
    }
    @Test
    public void HL_bien199(){
        SanPham sanPham = new SanPham("SP03", "Bao", 2, 200000, 199, "dz");
        assertTrue(service.themSp(sanPham));
    }
    @Test
    public void HL_bien200(){
        SanPham sanPham = new SanPham("SP04", "Bao", 2, 200000, 200, "dz");
        assertTrue(service.themSp(sanPham));
    }
    @Test
    public void KHL_bien0(){
        SanPham sanPham = new SanPham("SP05", "Bao", 2, 200000, 0, "dz");
        assertThrows(IllegalArgumentException.class, ()-> service.themSp(sanPham));
    }

    //validate

    @Test
    public void KHL_maTonTai(){
        SanPham sp1 = new SanPham("SP06", "Bao", 2, 200000, 5, "dz");
        assertTrue(service.themSp(sp1));
        SanPham sp2 = new SanPham("SP06", "Bao", 2, 200000, 6, "dz");
        assertThrows(IllegalArgumentException.class, ()-> service.themSp(sp2));
    }
}

