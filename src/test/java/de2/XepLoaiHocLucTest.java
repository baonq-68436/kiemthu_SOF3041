package de2;

import com.example.de2.XepLoaiHocLuc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class XepLoaiHocLucTest {
private XepLoaiHocLuc hocLuc;
@BeforeEach
    void setUp(){
    hocLuc = new XepLoaiHocLuc();
}

//test

    //bien 0
    @Test
public void bien0(){
    assertEquals("Yeu", hocLuc.xepLoai(0.0));
}
//4
    @Test
public void bien4(){
    assertEquals("Trung Binh", hocLuc.xepLoai(4.0));
}
//6
    @Test
public void bien6(){
    assertEquals("Gioi", hocLuc.xepLoai(6.0));
}
//8
    @Test
public void bien8(){
    assertEquals("Xuat sac", hocLuc.xepLoai(8.0));
}
//ngoai le diem = 11
    @Test
public void bien11(){
    assertThrows(IllegalArgumentException.class, ()-> hocLuc.xepLoai(11));
}
}