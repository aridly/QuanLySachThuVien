import java.util.Scanner;

public class Test
{
    static Scanner sc = new Scanner(System.in);
    static DSSach dsSach = new DSSach();

    public static void themMoiSach()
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
            System.out.println("Them sach thanh cong.");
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
            System.out.println("\n--- QUAN LY SACH THU VIEN (BTT10) ---");
            System.out.println("1. Them moi sach");
            System.out.println("2. Xuat danh sach sach");
            System.out.println("3. Cap nhat sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("6. Tinh tong tien tat ca cac cuon sach trong thu vien");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon)
            {
                case 1:
                    themMoiSach();
                    break;
                case 2:
                    dsSach.xuatDanhSach();
                    break;
                case 3:
                    capNhatSach();
                    break;
                case 4:
                    xoaSach();
                    break;
                case 5:
                    dsSach.thongKeTheoLoai();
                    break;
                case 6:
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
