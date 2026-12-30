package Bai4;

import java.time.LocalDate;

public class SachThamKhao extends Sach
{
    private double thue;

    public SachThamKhao()
    {
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan,
                        double thue)
    {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue()
    {
        return thue;
    }

    public void setThue(double thue)
    {
        if (!Double.isFinite(thue) || thue < 0)
        {
            throw new IllegalArgumentException("Thue phai la so khong am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien()
    {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toDongFile()
    {
        return "STK|" + super.toDongFile() + "|" + thue;
    }

    @Override
    public String toString()
    {
        return "Sach tham khao\n" + super.toString()
               + "\nThue: " + thue
               + "\nThanh tien: " + tinhThanhTien();
    }
}
