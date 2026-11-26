import java.util.ArrayList;
import java.util.Scanner;

public class Test
{
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Sach> danhSach = new ArrayList<Sach>();

    // Nhap danh sach cac loai sach
    public static void nhapDanhSach()
    {
        System.out.print("Nhap so cuon sach: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++)
        {
            System.out.println("\nNhap sach thu " + (i + 1));
            System.out.print("Chon loai (1: Sach giao khoa, 2: Sach tham khao): ");
            int loai = sc.nextInt();
            sc.nextLine();

            Sach s;
            if (loai == 1)
            {
                s = new SachGiaoKhoa();
            }
            else
            {
                s = new SachThamKhao();
            }
            s.nhap(sc);
            danhSach.add(s);
        }
    }

    // Xuat danh sach cac loai sach
    public static void xuatDanhSach()
    {
        if (danhSach.size() == 0)
        {
            System.out.println("Danh sach rong.");
            return;
        }

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa)
            {
                System.out.println("\n--- Sach giao khoa ---");
            }
            else
            {
                System.out.println("\n--- Sach tham khao ---");
            }
            s.xuat();
        }
    }

    // Tinh tong thanh tien cho tung loai
    public static void tinhTongThanhTien()
    {
        double tongSGK = 0;
        double tongSTK = 0;

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa)
            {
                tongSGK = tongSGK + s.tinhThanhTien();
            }
            else
            {
                tongSTK = tongSTK + s.tinhThanhTien();
            }
        }

        System.out.println("Tong thanh tien sach giao khoa: " + tongSGK);
        System.out.println("Tong thanh tien sach tham khao: " + tongSTK);
    }

    // Tinh trung binh cong don gia cua sach tham khao
    public static void trungBinhDonGiaSTK()
    {
        double tong = 0;
        int dem = 0;

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s instanceof SachThamKhao)
            {
                tong = tong + s.getDonGia();
                dem++;
            }
        }

        if (dem == 0)
        {
            System.out.println("Khong co sach tham khao.");
        }
        else
        {
            System.out.println("Trung binh cong don gia sach tham khao: " + (tong / dem));
        }
    }

    // Xuat cac sach giao khoa cua nha xuat ban X
    public static void xuatSGKTheoNXB()
    {
        System.out.print("Nhap nha xuat ban X: ");
        String x = sc.nextLine();
        boolean timThay = false;

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(x))
            {
                System.out.println();
                s.xuat();
                timThay = true;
            }
        }

        if (!timThay)
        {
            System.out.println("Khong co sach giao khoa cua nha xuat ban " + x);
        }
    }

    public static void main(String[] args)
    {
        int chon;

        do
        {
            System.out.println("\n--- QUAN LY SACH THU VIEN ---");
            System.out.println("1. Nhap danh sach sach");
            System.out.println("2. Xuat danh sach sach");
            System.out.println("3. Tinh tong thanh tien tung loai");
            System.out.println("4. Trung binh cong don gia sach tham khao");
            System.out.println("5. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon)
            {
                case 1:
                    nhapDanhSach();
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    tinhTongThanhTien();
                    break;
                case 4:
                    trungBinhDonGiaSTK();
                    break;
                case 5:
                    xuatSGKTheoNXB();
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
