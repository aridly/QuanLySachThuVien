import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public abstract class Sach implements ITinhTien
{
    private static final DateTimeFormatter DINH_DANG_NGAY =
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private LocalDate ngayNhap;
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
        setNgayNhap(LocalDate.now());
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
        if (ngayNhap != null && namXuatBan > ngayNhap.getYear())
        {
            throw new IllegalArgumentException("Nam xuat ban khong duoc sau nam nhap.");
        }
        this.namXuatBan = namXuatBan;
    }

    public LocalDate getNgayNhap()
    {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDate ngayNhap)
    {
        if (ngayNhap == null || ngayNhap.isAfter(LocalDate.now())
            || ngayNhap.getYear() < 1 || ngayNhap.getYear() < namXuatBan)
        {
            throw new IllegalArgumentException("Ngay nhap phai tu nam xuat ban den hom nay.");
        }
        this.ngayNhap = ngayNhap;
    }

    public static LocalDate docNgayNhap(String chuoi)
    {
        try
        {
            return LocalDate.parse(chuoi.trim(), DINH_DANG_NGAY);
        }
        catch (DateTimeParseException ex)
        {
            throw new IllegalArgumentException("Ngay nhap khong hop le. Dung dd/MM/yyyy.", ex);
        }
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

    public void nhap(Scanner sc)
    {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap ten sach: ");
        setTieuDe(sc.nextLine());
        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine());
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        setNgayNhap(docNgayNhap(sc.nextLine()));
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    public void kiemTraDayDu()
    {
        if (maSach == null || tieuDe == null || tacGia == null || namXuatBan == 0
            || ngayNhap == null || soLuong < 0 || nhaXuatBan == null)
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
               + "\nNgay nhap: " + ngayNhap.format(DINH_DANG_NGAY)
               + "\nDon gia: " + donGia
               + "\nSo luong: " + soLuong
               + "\nNha xuat ban: " + nhaXuatBan;
    }
}
