package Bai4;

import java.time.LocalDate;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrangMoiCu;

    public SachGiaoKhoa()
    {
    }

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan,
                        String tinhTrangMoiCu)
    {
        super(maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan);
        setTinhTrangMoiCu(tinhTrangMoiCu);
    }

    public String getTinhTrangMoiCu()
    {
        return tinhTrangMoiCu;
    }

    public void setTinhTrangMoiCu(String tinhTrangMoiCu)
    {
        if (tinhTrangMoiCu == null)
        {
            throw new IllegalArgumentException("Thieu tinh trang sach.");
        }
        String giaTri = tinhTrangMoiCu.trim();
        if ("moi".equalsIgnoreCase(giaTri))
        {
            this.tinhTrangMoiCu = "moi";
        }
        else if ("cu".equalsIgnoreCase(giaTri))
        {
            this.tinhTrangMoiCu = "cu";
        }
        else
        {
            throw new IllegalArgumentException("Tinh trang sach phai la 'moi' hoac 'cu'.");
        }
    }

    @Override
    public void kiemTraDayDu()
    {
        if (tinhTrangMoiCu == null)
        {
            throw new IllegalArgumentException("Thieu tinh trang sach giao khoa.");
        }
        super.kiemTraDayDu();
    }

    @Override
    public double tinhThanhTien()
    {
        if ("cu".equals(tinhTrangMoiCu))
        {
            return getDonGia() * 0.5 * getSoLuong();
        }
        return getDonGia() * getSoLuong();
    }

    @Override
    public String toDongFile()
    {
        return "SGK|" + super.toDongFile() + "|" + tinhTrangMoiCu;
    }

    @Override
    public String toString()
    {
        return "Sach giao khoa\n" + super.toString()
               + "\nTinh trang: " + tinhTrangMoiCu
               + "\nThanh tien: " + tinhThanhTien();
    }
}
