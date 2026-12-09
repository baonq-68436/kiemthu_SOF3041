package de3;

import com.example.de3.TinhTongSoLe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TinhTongSoLeTest {
    private TinhTongSoLe tinhTongSoLe;
    @BeforeEach
    void setUp(){
        tinhTongSoLe = new TinhTongSoLe();
    }

    //HL 1,2,499,500
    //KHL 0,501

    @Test
    public void HL_bien1(){
        int thucTe = tinhTongSoLe.tinhTong(1, 500);
        int mongMuon = 62500;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien2(){
        int thucTe = tinhTongSoLe.tinhTong(2, 500);
        int mongMuon = 62499;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien499(){
        int thucTe = tinhTongSoLe.tinhTong(2, 499);
        int mongMuon = 62499;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien500(){
        int thucTe = tinhTongSoLe.tinhTong(10, 500);
        int mongMuon = 62475;
        assertEquals(mongMuon, thucTe);
    }


    @Test
    public void KHL_bien0(){
        int thucTe = tinhTongSoLe.tinhTong(1, 500);
        int mongMuon = 62500;
        assertThrows(IllegalArgumentException.class, ()-> tinhTongSoLe.tinhTong(0, 0)) ;
    }
}
