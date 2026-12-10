package de1;

import com.example.de1.SinhVien;
import com.example.de1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("SV001", "Nguyen Van A", 20, 7.5f, 3, "CNTT"));
    }

    // diem hop le: 0.0, 0.1, 9.9, 10.0
    // diem KHL  : -0.1, 10.1

    // --- Bien duoi diem ---

    // diem = 0.0 (bien min hop le)
    @Test
    public void bien_diem0() {
        assertTrue(service.suaSV("SV001", 0.0f));
    }

    // diem = 0.1 (vua tren bien duoi)
    @Test
    public void bien_diem0_1() {
        assertTrue(service.suaSV("SV001", 0.1f));
    }

    // diem = -0.1 (duoi bien duoi - KHL)
    @Test
    public void bien_diemAm_KHL() {
        assertThrows(IllegalArgumentException.class, () -> service.suaSV("SV001", -0.1f));
    }

    // --- Bien tren diem ---

    // diem = 10.0 (bien max hop le)
    @Test
    public void bien_diem10() {
        assertTrue(service.suaSV("SV001", 10.0f));
    }

    // diem = 9.9 (vua duoi bien tren)
    @Test
    public void bien_diem9_9() {
        assertTrue(service.suaSV("SV001", 9.9f));
    }

    // diem = 10.1 (vuot bien tren - KHL)
    @Test
    public void bien_diem10_1_KHL() {
        assertThrows(IllegalArgumentException.class, () -> service.suaSV("SV001", 10.1f));
    }

    // --- Phan vung tuong duong ---

    // EP hop le: diem giua khoang
    @Test
    public void EP_hopLe_diem5() {
        assertTrue(service.suaSV("SV001", 5.0f));
    }

    // EP KHL: ID khong ton tai
    @Test
    public void EP_KHL_idKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> service.suaSV("SV999", 7.0f));
    }

    // --- Validate them() ---

    // maSV rong
    @Test
    public void KHL_maSVRong() {
        assertThrows(IllegalArgumentException.class,
            () -> service.them(new SinhVien("", "Nguyen Van B", 20, 8.0f, 2, "CNTT")));
    }

    // tenSV rong
    @Test
    public void KHL_tenSVRong() {
        assertThrows(IllegalArgumentException.class,
            () -> service.them(new SinhVien("SV002", "", 20, 8.0f, 2, "CNTT")));
    }

    // chuyenNganh rong
    @Test
    public void KHL_chuyenNganhRong() {
        assertThrows(IllegalArgumentException.class,
            () -> service.them(new SinhVien("SV003", "Le Van C", 20, 8.0f, 2, "")));
    }

    // sv null
    @Test
    public void KHL_svNull() {
        assertThrows(IllegalArgumentException.class, () -> service.them(null));
    }
}
