package de1;

import com.example.de1.KiemTraTuoi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KiemTraTuoiTest {
    private KiemTraTuoi kiemTraTuoi;

    @BeforeEach
    void setUp() {
        kiemTraTuoi = new KiemTraTuoi();
    }

    // tuoi hop le: 18, 19, 59, 60
    // tuoi KHL  : 17, 61

    // --- Bien duoi ---

    // tuoi = 18 (bien min hop le)
    @Test
    public void bien_tuoi18() {
        assertTrue(kiemTraTuoi.kiemTra(18));
    }

    // tuoi = 19 (vua tren bien duoi)
    @Test
    public void bien_tuoi19() {
        assertTrue(kiemTraTuoi.kiemTra(19));
    }

    // tuoi = 17 (duoi bien duoi - KHL)
    @Test
    public void bien_tuoi17_KHL() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(17));
    }

    // --- Bien tren ---

    // tuoi = 60 (bien max hop le)
    @Test
    public void bien_tuoi60() {
        assertTrue(kiemTraTuoi.kiemTra(60));
    }

    // tuoi = 59 (vua duoi bien tren)
    @Test
    public void bien_tuoi59() {
        assertTrue(kiemTraTuoi.kiemTra(59));
    }

    // tuoi = 61 (vuot bien tren - KHL)
    @Test
    public void bien_tuoi61_KHL() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(61));
    }

    // --- Phan vung tuong duong ---

    // EP hop le: tuoi giua khoang
    @Test
    public void EP_hopLe_tuoi30() {
        assertTrue(kiemTraTuoi.kiemTra(30));
    }

    // EP KHL: tuoi am
    @Test
    public void EP_KHL_tuoiAm() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(-1));
    }

    // EP KHL: tuoi qua lon
    @Test
    public void EP_KHL_tuoi100() {
        assertThrows(IllegalArgumentException.class, () -> kiemTraTuoi.kiemTra(100));
    }
}
