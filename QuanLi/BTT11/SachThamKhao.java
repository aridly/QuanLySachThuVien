import java.util.Scanner;

public class SachThamKhao extends Sach
{
    private double thue;

    public SachThamKhao()
    {
        super();
    }

    public SachThamKhao(String maSach, int ngay, int thang, int nam,
                        double donGia, int soLuong, String nhaXuatBan,
                        double thue)
    {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    public double getThue()
    {
        return thue;
    }

    public void setThue(double thue)
    {
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        nhapThue(sc);
        tinhThanhTien();
    }

    @Override
    public void nhapThongTinCapNhat(Scanner sc)
    {
        super.nhapThongTinCapNhat(sc);
        nhapThue(sc);
        tinhThanhTien();
    }

    private void nhapThue(Scanner sc)
    {
        System.out.print("Nhap thue: ");
        thue = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public double tinhThanhTien()
    {
        thanhTien = getSoLuong() * getDonGia() + thue;
        return thanhTien;
    }

    @Override
    public void xuat()
    {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
