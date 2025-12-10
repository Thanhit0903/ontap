package com.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter@Getter@NoArgsConstructor@AllArgsConstructor
public class NhanVien {
    private String maNV;
    private String tenNV;
    private int tuoi;
    private double luong;
    private String phongBan;
}
