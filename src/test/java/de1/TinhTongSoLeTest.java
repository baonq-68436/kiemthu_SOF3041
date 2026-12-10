package de1;

import com.example.de1.TinhTongSoLe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TinhTongSoLeTest {
    private TinhTongSoLe tinhTong;

    @BeforeEach
    void setUp() {
        tinhTong = new TinhTongSoLe();
    }

    // Ket qua mau: tong so le tu 1 den 5 = 1+3+5 = 9
    // tong so le tu 1 den 1 = 1
    // tong so le tu 1 den 500 = 1+3+...+499 = 62500

    // --- Bien duoi ---

    // a = 1 (bien min hop le)
    @Test
    public void bien_a1_b5() {
        assertEquals(9, tinhTong.tinhTong(1, 5));
    }

    // a = 2 (vua tren bien duoi)
    @Test
    public void bien_a2_b5() {
        assertEquals(8, tinhTong.tinhTong(2, 5));  // 3+5 = 8
    }

    // a = 0 (duoi bien duoi - KHL)
    @Test
    public void bien_a0_KHL() {
        assertThrows(IllegalArgumentException.class, () -> tinhTong.tinhTong(0, 5));
    }

    // --- Bien tren ---

    // b = 500 (bien max hop le)
    @Test
    public void bien_a1_b500() {
        assertEquals(62500, tinhTong.tinhTong(1, 500));
    }

    // b = 499 (vua duoi bien tren)
    @Test
    public void bien_a1_b499() {
        assertEquals(62500, tinhTong.tinhTong(1, 499)); // 1+3+...+499 = 62500
    }

    // b = 501 (vuot bien tren - KHL)
    @Test
    public void bien_a1_b501_KHL() {
        assertThrows(IllegalArgumentException.class, () -> tinhTong.tinhTong(1, 501));
    }

    // --- Phan vung tuong duong ---

    // EP hop le: gia tri giua khoang
    @Test
    public void EP_hopLe_a1_b9() {
        assertEquals(25, tinhTong.tinhTong(1, 9)); // 1+3+5+7+9 = 25
    }

    // EP hop le: chi co 1 so le
    @Test
    public void EP_hopLe_a1_b1() {
        assertEquals(1, tinhTong.tinhTong(1, 1));
    }

    // EP khong hop le: a am
    @Test
    public void EP_KHL_aAm() {
        assertThrows(IllegalArgumentException.class, () -> tinhTong.tinhTong(-1, 10));
    }

    // EP khong hop le: a > b
    @Test
    public void EP_KHL_aLonHonB() {
        assertThrows(IllegalArgumentException.class, () -> tinhTong.tinhTong(10, 5));
    }
}
