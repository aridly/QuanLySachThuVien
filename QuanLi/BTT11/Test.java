import java.util.Scanner;

public class Test
{
    static Scanner sc = new Scanner(System.in);
    static DSSach dsSach = new DSSach();

    public static void themDoiTuongSachCoSan()
    {
        System.out.print("Chon loai sach (1: Sach giao khoa, 2: Sach tham khao): ");
        int loai = sc.nextInt();
        sc.nextLine();

        Sach s;
        if (loai == 1)
        {
            s = new SachGiaoKhoa();
        }
        else if (loai == 2)
        {
            s = new SachThamKhao();
        }
        else
        {
            System.out.println("Loai sach khong hop le!");
            return;
        }

        s.nhap(sc);
        if (dsSach.themSach(s))
        {
            System.out.println("Da them doi tuong Sach thanh cong.");
        }
        else
        {
            System.out.println("Ma sach da ton tai, khong the them!");
        }
    }

    public static void themSachThamKhaoTuThongTin()
    {
        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (ngay): ");
        int ngay = sc.nextInt();
        System.out.print("Nhap ngay nhap (thang): ");
        int thang = sc.nextInt();
        System.out.print("Nhap ngay nhap (nam): ");
        int nam = sc.nextInt();
        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();
        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();
        System.out.print("Nhap thue: ");
        double thue = sc.nextDouble();
        sc.nextLine();

        if (dsSach.themSach(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, thue))
        {
            System.out.println("Da tao va them SachThamKhao thanh cong.");
        }
        else
        {
            System.out.println("Ma sach da ton tai, khong the them!");
        }
    }

    public static void themSachGiaoKhoaTuThongTin()
    {
        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (ngay): ");
        int ngay = sc.nextInt();
        System.out.print("Nhap ngay nhap (thang): ");
        int thang = sc.nextInt();
        System.out.print("Nhap ngay nhap (nam): ");
        int nam = sc.nextInt();
        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();
        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();

        String tinhTrangMoiCu;
        do
        {
            System.out.print("Nhap tinh trang (moi/cu): ");
            tinhTrangMoiCu = sc.nextLine().trim();
        }
        while (!tinhTrangMoiCu.equalsIgnoreCase("moi") && !tinhTrangMoiCu.equalsIgnoreCase("cu"));

        if (dsSach.themSach(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu))
        {
            System.out.println("Da tao va them SachGiaoKhoa thanh cong.");
        }
        else
        {
            System.out.println("Ma sach da ton tai, khong the them!");
        }
    }

    public static void capNhatSach()
    {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();

        if (dsSach.capNhatSach(ma, sc))
        {
            System.out.println("Cap nhat sach thanh cong.");
        }
        else
        {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public static void xoaSach()
    {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        if (dsSach.xoaSach(ma))
        {
            System.out.println("Xoa sach thanh cong.");
        }
        else
        {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public static void main(String[] args)
    {
        int chon;

        do
        {
            System.out.println("\n--- QUAN LY SACH THU VIEN (BTT11 - DA HINH) ---");
            System.out.println("1. Them mot doi tuong Sach da tao san");
            System.out.println("2. Tao va them SachThamKhao (thong tin co ban + thue)");
            System.out.println("3. Tao va them SachGiaoKhoa (thong tin co ban + tinhTrangMoiCu)");
            System.out.println("4. Xuat danh sach sach");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke theo loai sach");
            System.out.println("8. Tinh tong tien tat ca cac cuon sach trong thu vien");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon)
            {
                case 1:
                    themDoiTuongSachCoSan();
                    break;
                case 2:
                    themSachThamKhaoTuThongTin();
                    break;
                case 3:
                    themSachGiaoKhoaTuThongTin();
                    break;
                case 4:
                    dsSach.xuatDanhSach();
                    break;
                case 5:
                    capNhatSach();
                    break;
                case 6:
                    xoaSach();
                    break;
                case 7:
                    dsSach.thongKeTheoLoai();
                    break;
                case 8:
                    System.out.println("Tong tien cua tat ca cac cuon sach trong thu vien: "
                                       + dsSach.tinhTongTienTatCaSach());
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
        while (chon != 0);

        sc.close();
    }
}
