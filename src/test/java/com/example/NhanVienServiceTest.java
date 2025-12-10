package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    private  NhanVienService service;

    @BeforeEach
    public void setUp() {
        service = new NhanVienService();
    }

    //Test hàm thêm phân vùng lương hợp lệ
    @Test
    public void testThemNhanVien_LuongHopLe8tr() {
        NhanVien nv = new NhanVien("NV01", "Nguyen Van A", 25,8_000_000,"Ke Toan");
        assertTrue(service.themNhanVien(nv));
    }
    @Test
    public void testThemNhanVien_LuongHopLe99tr() {
        NhanVien nv = new NhanVien("NV02", "Tran Thi B", 30,99_000_000,"Nhan Su");
        assertTrue(service.themNhanVien(nv));
    }
    @Test
    public void testThemNhanVien_LuongHopLe1tr() {
        NhanVien nv = new NhanVien("NV03", "Le Van C", 28, 1_000_000, "IT");
        assertTrue(service.themNhanVien(nv));
    }
    //Test hàm thêm phân vùng lương không hợp lệ
    @Test
    public void testThemNhanVien_LuongKhongHopLe_0() {
        NhanVien nv = new NhanVien("NV04", "Pham Thi D", 22, 0,"Marketing");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.themNhanVien(nv));
        assertEquals("Lương phải > 0 và <= 100,000,000", exception.getMessage());
    }
    @Test
    public void testThemNhanVien_LuongKhongHopLe_Am() {
        NhanVien nv = new NhanVien("NV05", "Hoang Van E", 35, -5_000_000,"Sales");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.themNhanVien(nv));
        assertEquals("Lương phải > 0 và <= 100,000,000", exception.getMessage());
    }
    @Test
    public void testThemNhanVien_LuongKhongHopLe_Tren100tr() {
        NhanVien nv = new NhanVien("NV06", "Vu Thi F", 29, 150_000_000,"R&D");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.themNhanVien(nv));
        assertEquals("Lương phải > 0 và <= 100,000,000", exception.getMessage());
    }
    @Test
    public void testThemNhanVien_Null() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.themNhanVien(null));
        assertEquals("Đối tượng nhân viên không được null", exception.getMessage());
    }
    @Test
    public void testThemNhanVien_TenTrong() {
        NhanVien nv = new NhanVien("NV07", "", 26, 10_000_000,"Logistics");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.themNhanVien(nv));
        assertEquals("Các trường không được để trống", exception.getMessage());
    }

    //Test hàm sửa nhân viên
    @Test
    public void testSuaNhanVien_HopLe() {
        service.themNhanVien(new NhanVien("NV01", "Nguyen Van A", 25, 8000000, "Ke Toan"));
        NhanVien nvMoi = new NhanVien("NV01", "Nguyen Van A", 26, 9000000, "Ke Toan");
        assertTrue(service.suaNhanVien("NV01", nvMoi));
    }
    //viết thêm case sửa lương hợp lệ 1tr,99 tr, 5 tr
    @Test
    public void testSuaNhanVien_LuongHopLe1tr() {
        service.themNhanVien(new NhanVien("NV02", "Tran Thi B", 30, 2000000, "Nhan Su"));
        NhanVien nvMoi = new NhanVien("NV02", "Tran Thi B", 30, 1_000_000, "Nhan Su");
        assertTrue(service.suaNhanVien("NV02", nvMoi));
    }
    @Test
    public void testSuaNhanVien_LuongHopLe99tr() {
        service.themNhanVien(new NhanVien("NV03", "Le Van C", 28, 50000000, "IT"));
        NhanVien nvMoi = new NhanVien("NV03", "Le Van C", 28, 99_000_000, "IT");
        assertTrue(service.suaNhanVien("NV03", nvMoi));
    }
    @Test
    public void testSuaNhanVien_LuongHopLe5tr() {
        service.themNhanVien(new NhanVien("NV04", "Pham Thi D", 22, 3000000, "Marketing"));
        NhanVien nvMoi = new NhanVien("NV04", "Pham Thi D", 22, 5_000_000, "Marketing");
        assertTrue(service.suaNhanVien("NV04", nvMoi));
    }

    //Test hàm sửa không hợp lệ
    @Test
    public void testSuaNhanVien_KhongHopLe_MaTrong() {
        NhanVien nvMoi = new NhanVien("NV05", "Hoang Van E", 35, 5000000, "Sales");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien("", nvMoi));
        assertEquals("Mã nhân viên không hợp lệ", exception.getMessage());
    }
    @Test
    public void testSuaNhanVien_KhongHopLe_MaNull() {
        NhanVien nvMoi = new NhanVien("NV06", "Vu Thi F", 29, 7000000, "R&D");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien(null, nvMoi));
        assertEquals("Mã nhân viên không hợp lệ", exception.getMessage());
    }
    @Test
    public void testSuaNhanVien_KhongHopLe_Null() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien("NV07", null));
        assertEquals("Đối tượng nhân viên mới không được null", exception.getMessage());
    }
    @Test
    public void testSuaNhanVien_KhongHopLe_TenTrong() {
        NhanVien nvMoi = new NhanVien("NV08", "", 26, 10000000, "Logistics");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien("NV08", nvMoi));
        assertEquals("Các trường không được để trống", exception.getMessage());
    }
    @Test
    public void testSuaNhanVien_KhongHopLe_LuongAm() {
        NhanVien nvMoi = new NhanVien("NV09", "Le Thi G", 27, -2000000, "Support");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien("NV09", nvMoi));
        assertEquals("Lương phải > 0 và <= 100,000,000", exception.getMessage());
    }
    @Test
    public void testSuaNhanVien_KhongHopLe_LuongTren100tr() {
        NhanVien nvMoi = new NhanVien("NV10", "Dang Van H", 32, 150000000, "Development");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> service.suaNhanVien("NV10", nvMoi));
        assertEquals("Lương phải > 0 và <= 100,000,000", exception.getMessage());
    }
}