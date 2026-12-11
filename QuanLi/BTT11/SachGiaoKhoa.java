import java.util.Scanner;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrangMoiCu;

    public SachGiaoKhoa()
    {
        super();
    }

    public SachGiaoKhoa(String maSach, int ngay, int thang, int nam,
                        double donGia, int soLuong, String nhaXuatBan,
                        String tinhTrangMoiCu)
    {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
        tinhThanhTien();
    }

    public String getTinhTrangMoiCu()
    {
        return tinhTrangMoiCu;
    }

    public void setTinhTrangMoiCu(String tinhTrangMoiCu)
    {
        this.tinhTrangMoiCu = tinhTrangMoiCu;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        nhapTinhTrang(sc);
        tinhThanhTien();
    }

    @Override
    public void nhapThongTinCapNhat(Scanner sc)
    {
        super.nhapThongTinCapNhat(sc);
        nhapTinhTrang(sc);
        tinhThanhTien();
    }

    private void nhapTinhTrang(Scanner sc)
    {
        do
        {
            System.out.print("Nhap tinh trang (moi/cu): ");
            tinhTrangMoiCu = sc.nextLine().trim();
        }
        while (!tinhTrangMoiCu.equalsIgnoreCase("moi") && !tinhTrangMoiCu.equalsIgnoreCase("cu"));
    }

    @Override
    public double tinhThanhTien()
    {
        if ("moi".equalsIgnoreCase(tinhTrangMoiCu))
        {
            thanhTien = getSoLuong() * getDonGia();
        }
        else
        {
            thanhTien = getSoLuong() * getDonGia() * 0.5;
        }
        return thanhTien;
    }

    @Override
    public void xuat()
    {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrangMoiCu);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
