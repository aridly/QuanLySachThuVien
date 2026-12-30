package Bai3;

import java.time.Year;

public abstract class Sach implements ITinhTien
{
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong = -1;
    private String nhaXuatBan;

    protected Sach()
    {
    }

    protected Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                   double donGia, int soLuong, String nhaXuatBan)
    {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach()
    {
        return maSach;
    }

    public void setMaSach(String maSach)
    {
        this.maSach = kiemTraChuoi(maSach, "Ma sach");
    }

    public String getTieuDe()
    {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe)
    {
        this.tieuDe = kiemTraChuoi(tieuDe, "Tieu de");
    }

    public String getTacGia()
    {
        return tacGia;
    }

    public void setTacGia(String tacGia)
    {
        this.tacGia = kiemTraChuoi(tacGia, "Tac gia");
    }

    public int getNamXuatBan()
    {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan)
    {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1 || namXuatBan > namHienTai)
        {
            throw new IllegalArgumentException("Nam xuat ban phai tu 1 den " + namHienTai + ".");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia()
    {
        return donGia;
    }

    public void setDonGia(double donGia)
    {
        if (!Double.isFinite(donGia) || donGia < 0)
        {
            throw new IllegalArgumentException("Don gia phai la so khong am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong()
    {
        return soLuong;
    }

    public void setSoLuong(int soLuong)
    {
        if (soLuong < 0)
        {
            throw new IllegalArgumentException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan()
    {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan)
    {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nha xuat ban");
    }

    private static String kiemTraChuoi(String giaTri, String tenTruong)
    {
        if (giaTri == null || giaTri.trim().isEmpty())
        {
            throw new IllegalArgumentException(tenTruong + " khong duoc de trong.");
        }
        return giaTri.trim();
    }

    public void kiemTraDayDu()
    {
        if (maSach == null || tieuDe == null || tacGia == null || namXuatBan == 0
            || soLuong < 0 || nhaXuatBan == null)
        {
            throw new IllegalArgumentException("Thieu thong tin sach.");
        }
        if (!Double.isFinite(tinhThanhTien()))
        {
            throw new IllegalArgumentException("Thanh tien vuot gioi han cho phep.");
        }
    }

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString()
    {
        return "Ma sach: " + maSach
               + "\nTieu de: " + tieuDe
               + "\nTac gia: " + tacGia
               + "\nNam xuat ban: " + namXuatBan
               + "\nDon gia: " + donGia
               + "\nSo luong: " + soLuong
               + "\nNha xuat ban: " + nhaXuatBan;
    }
}
