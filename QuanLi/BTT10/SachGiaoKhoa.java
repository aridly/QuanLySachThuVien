import java.util.Scanner;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrang;

    public SachGiaoKhoa()
    {
        super();
    }

    public SachGiaoKhoa(String maSach, int ngay, int thang, int nam,
                        double donGia, int soLuong, String nhaXuatBan,
                        String tinhTrang)
    {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    public String getTinhTrang()
    {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang)
    {
        this.tinhTrang = tinhTrang;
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
            tinhTrang = sc.nextLine().trim();
        }
        while (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"));
    }

    @Override
    public double tinhThanhTien()
    {
        if ("moi".equalsIgnoreCase(tinhTrang))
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
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
