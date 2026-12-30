import java.util.Scanner;

public class SachThamKhao extends Sach
{
    private double thue;

    public SachThamKhao()
    {
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan,
                        double thue)
    {
        super(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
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
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        System.out.print("Nhap thue (so tien): ");
        setThue(Double.parseDouble(sc.nextLine().trim()));
    }

    @Override
    public double tinhThanhTien()
    {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString()
    {
        return "Sach tham khao\n" + super.toString()
               + "\nThue: " + thue
               + "\nThanh tien: " + tinhThanhTien();
    }
}
