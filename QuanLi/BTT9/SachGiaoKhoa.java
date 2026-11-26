import java.util.Scanner;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrang; // "moi" hoac "cu"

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
    }

    public String getTinhTrang()
    {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang)
    {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);

        do
        {
            System.out.print("Nhap tinh trang (moi/cu): ");
            tinhTrang = sc.nextLine();
        }
        while (!tinhTrang.equals("moi") && !tinhTrang.equals("cu"));
    }

    @Override
    public double tinhThanhTien()
    {
        if (tinhTrang.equals("moi"))
        {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void xuat()
    {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
