import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    public SinhVienService service;

    @BeforeEach
    public void setup(){
        service = new SinhVienService();
        service.them(new SinhVien("TH001", "Quang", "CNTT", 17, 0f, 4));
    }

    public SinhVien sv(float diemTB){
        return new SinhVien("TH001", "Quang", "CNTT", 18, diemTB, 5);
    }

    @Test
    public void HL_1d(){
        boolean thucte = service.sua(sv(1f));
        assertTrue(thucte);
        assertEquals(1f, service.timtheoMa("TH001").getDiemTB());
    }

    @Test
    public void HL_10d(){
        boolean thucte = service.sua(sv(10f));
        assertTrue(thucte);
        assertEquals(10f, service.timtheoMa("TH001").getDiemTB());
    }

    @Test
    public void KHL_maSV_botrong(){
        SinhVien sv = new SinhVien(null, "Quang", "CNTT", 17, 0f, 4);
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void KHL_ten_botrong(){
        SinhVien sv = new SinhVien("TH001", null, "CNTT", 17, 0f, 4);
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void KHL_chuyenNganh_botrong(){
        SinhVien sv = new SinhVien("TH001", "Quang", null, 17, 0f, 4);
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

}