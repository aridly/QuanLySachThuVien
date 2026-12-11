import java.util.Scanner;

public abstract class Sach implements IThanhtien
{
    private String maSach;
    private int ngay;
    private int thang;
    private int nam;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    protected double thanhTien;

    public Sach()
    {
    }

    public Sach(String maSach, int ngay, int thang, int nam,
                double donGia, int soLuong, String nhaXuatBan)
    {
        this.maSach = maSach;
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach()
    {
        return maSach;
    }

    public void setMaSach(String maSach)
    {
        this.maSach = maSach;
    }

    public int getNgay()
    {
        return ngay;
    }

    public void setNgay(int ngay)
    {
        this.ngay = ngay;
    }

    public int getThang()
    {
        return thang;
    }

    public void setThang(int thang)
    {
        this.thang = thang;
    }

    public int getNam()
    {
        return nam;
    }

    public void setNam(int nam)
    {
        this.nam = nam;
    }

    public double getDonGia()
    {
        return donGia;
    }

    public void setDonGia(double donGia)
    {
        this.donGia = donGia;
    }

    public int getSoLuong()
    {
        return soLuong;
    }

    public void setSoLuong(int soLuong)
    {
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan()
    {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan)
    {
        this.nhaXuatBan = nhaXuatBan;
    }

    public double getThanhTien()
    {
        return tinhThanhTien();
    }

    protected void nhapThongTinCoBan(Scanner sc)
    {
        System.out.print("Nhap ngay nhap (ngay): ");
        ngay = sc.nextInt();
        System.out.print("Nhap ngay nhap (thang): ");
        thang = sc.nextInt();
        System.out.print("Nhap ngay nhap (nam): ");
        nam = sc.nextInt();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap so luong: ");
        soLuong = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void nhap(Scanner sc)
    {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();

        nhapThongTinCoBan(sc);
    }

    public void nhapThongTinCapNhat(Scanner sc)
    {
        nhapThongTinCoBan(sc);
    }

    @Override
    public abstract double tinhThanhTien();

    public void xuat()
    {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngay + "/" + thang + "/" + nam);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}
