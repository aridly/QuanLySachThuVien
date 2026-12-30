import java.time.Year;
import java.util.Scanner;

public class Sach
{
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private int loaiSach = 4;

    public Sach()
    {
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                double donGia, int soLuong)
    {
        this(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, 4);
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                double donGia, int soLuong, int loaiSach)
    {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setLoaiSach(loaiSach);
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
        this.tieuDe = kiemTraChuoi(tieuDe, "Ten sach");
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
        if (!Double.isFinite(donGia) || donGia <= 0)
        {
            throw new IllegalArgumentException("Don gia phai lon hon 0.");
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

    public int getLoaiSach()
    {
        return loaiSach;
    }

    public void setLoaiSach(int loaiSach)
    {
        if (loaiSach < 1 || loaiSach > 4)
        {
            throw new IllegalArgumentException("Loai sach phai tu 1 den 4.");
        }
        this.loaiSach = loaiSach;
    }

    private static String kiemTraChuoi(String giaTri, String tenTruong)
    {
        if (giaTri == null || giaTri.trim().isEmpty())
        {
            throw new IllegalArgumentException(tenTruong + " khong duoc de trong.");
        }
        return giaTri.trim();
    }

    private static String docChuoi(Scanner sc)
    {
        String chuoi = sc.nextLine();
        while (chuoi.trim().isEmpty())
        {
            System.out.print("Khong duoc de trong. Nhap lai: ");
            chuoi = sc.nextLine();
        }
        return chuoi;
    }

    public static int docSoNguyen(Scanner sc)
    {
        while (!sc.hasNextInt())
        {
            sc.nextLine();
            System.out.print("Vui long nhap so nguyen: ");
        }
        int so = sc.nextInt();
        if (sc.hasNextLine())
        {
            sc.nextLine();
        }
        return so;
    }

    private static double docDonGia(Scanner sc)
    {
        while (!sc.hasNextDouble())
        {
            sc.nextLine();
            System.out.print("Vui long nhap don gia bang so, vi du 30000: ");
        }
        double gia = sc.nextDouble();
        sc.nextLine();
        return gia;
    }

    public void nhap(Scanner sc)
    {
        System.out.print("Nhap ma sach: ");
        setMaSach(docChuoi(sc));

        System.out.print("Nhap ten sach: ");
        setTieuDe(docChuoi(sc));

        System.out.print("Nhap tac gia: ");
        setTacGia(docChuoi(sc));

        System.out.print("Nhap nam xuat ban: ");
        int nam = docSoNguyen(sc);
        int namHienTai = Year.now().getValue();
        while (nam < 1 || nam > namHienTai)
        {
            System.out.print("Nam xuat ban phai tu 1 den " + namHienTai + ". Nhap lai: ");
            nam = docSoNguyen(sc);
        }
        setNamXuatBan(nam);

        System.out.print("Nhap don gia (VND, vi du 30000): ");
        double gia = docDonGia(sc);
        while (!Double.isFinite(gia) || gia <= 0)
        {
            System.out.print("Don gia phai lon hon 0. Nhap lai: ");
            gia = docDonGia(sc);
        }
        setDonGia(gia);

        System.out.print("Nhap so luong: ");
        int soLuong = docSoNguyen(sc);
        while (soLuong < 0)
        {
            System.out.print("So luong khong duoc am. Nhap lai: ");
            soLuong = docSoNguyen(sc);
        }
        setSoLuong(soLuong);

        System.out.println("1. Giao khoa   2. Tham khao   3. Chuyen nganh   4. Khac");
        System.out.print("Nhap loai sach: ");
        if (sc.hasNextLine())
        {
            int loai = docSoNguyen(sc);
            while (loai < 1 || loai > 4)
            {
                System.out.print("Chon loai tu 1 den 4: ");
                loai = docSoNguyen(sc);
            }
            setLoaiSach(loai);
        }
    }

    public String tenLoaiSach()
    {
        switch (loaiSach)
        {
            case 1:
                return "Sach giao khoa";
            case 2:
                return "Sach tham khao";
            case 3:
                return "Sach chuyen nganh";
            default:
                return "Sach khac";
        }
    }

    public String phanLoaiGia()
    {
        if (donGia < 50000)
            return "Sach gia thap";
        if (donGia <= 100000)
            return "Sach gia trung binh";
        if (donGia <= 200000)
            return "Sach gia cao";
        return "Sach gia dac biet";
    }

    public String phanLoaiTonKho()
    {
        if (soLuong == 0)
            return "Het sach";
        if (soLuong <= 5)
            return "Sap het";
        if (soLuong <= 20)
            return "Con it";
        return "Con nhieu";
    }

    public double tinhThanhTien()
    {
        return donGia * soLuong;
    }

    public double tinhPhiVanChuyen()
    {
        return tinhThanhTien() * 0.05;
    }

    public double tinhTongTienNhap()
    {
        return tinhThanhTien() + tinhPhiVanChuyen();
    }

    public void hienThiThongTin()
    {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tieuDe);
        System.out.println("Loai sach: " + tenLoaiSach());
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("Don gia: " + donGia + " VND");
        System.out.println("Phan loai gia: " + phanLoaiGia());
        System.out.println("So luong: " + soLuong);
        System.out.println("Ton kho: " + phanLoaiTonKho());
        System.out.println("Thanh tien: " + tinhThanhTien() + " VND");
        System.out.println("Phi van chuyen (5%): " + tinhPhiVanChuyen() + " VND");
        System.out.println("Tong tien nhap: " + tinhTongTienNhap() + " VND");
    }
}
