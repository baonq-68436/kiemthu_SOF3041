package de2;

import com.example.de2.BaiHat;
import com.example.de2.BaiHatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service = new BaiHatService();
    }

    //2.50 2.5 7 6.9
    //2.4 7.1

    @Test
    public void bienHL_2_50(){
        BaiHat baiHat = new BaiHat("BH001", "Bao", "Phuong", 2.50f, "vpop");
        assertTrue(service.themBaiHat(baiHat));
    }
    @Test
    public void bienHL_2_60(){
        BaiHat baiHat = new BaiHat("BH002", "Bao", "Phuong", 2.60f, "vpop");
        assertTrue(service.themBaiHat(baiHat));
    }
    @Test
    public void bienHL_6_90(){
        BaiHat baiHat = new BaiHat("BH003", "Bao", "Phuong", 6.90f, "vpop");
        assertTrue(service.themBaiHat(baiHat));
    }
    @Test
    public void bienHL_7(){
        BaiHat baiHat = new BaiHat("BH004", "Bao", "Phuong", 7.00f, "vpop");
        assertTrue(service.themBaiHat(baiHat));
    }
    @Test
    public void bienKHL_2_40(){
        BaiHat baiHat = new BaiHat("BH005", "Bao", "Phuong", 2.40f, "vpop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(baiHat));
    }

    @Test
    public void KHL_MaTrong(){
        BaiHat baiHat = new BaiHat("", "Bao", "Phuong", 2.50f, "vpop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBaiHat(baiHat));
    }

    @Test
    public void KHL_TenTrong(){
        BaiHat baiHat = new BaiHat("BH006", "", "Phuong", 2.50f, "vpop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBaiHat(baiHat));
    }
    @Test
    public void KHL_TenCaSiTrong(){
        BaiHat baiHat = new BaiHat("BH007", "Bao", "", 2.50f, "vpop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBaiHat(baiHat));
    }
    @Test
    public void KHL_TheLoaiTrong(){
        BaiHat baiHat = new BaiHat("BH008", "Bao", "Phuong", 2.50f, "");
        assertThrows(IllegalArgumentException.class, ()-> service.themBaiHat(baiHat));
    }
}
