import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Test
{
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Sach> danhSach = new ArrayList<Sach>();

    private static void nhapThemSach()
    {
        System.out.print("Nhap so dau sach muon them: ");
        int n = Sach.docSoNguyen(sc);
        if (n <= 0)
        {
            System.out.println("So dau sach phai lon hon 0.");
            return;
        }

        for (int i = 0; i < n; i++)
        {
            System.out.println("\nNhap sach thu " + (i + 1));
            Sach sach = new Sach();
            sach.nhap(sc);
            danhSach.add(sach);
            sach.hienThiThongTin();
        }
    }

    private static void tinhTong()
    {
        long tongSoLuong = 0;
        double tongGiaTri = 0;
        double tongTienNhap = 0;
        for (Sach sach : danhSach)
        {
            tongSoLuong += sach.getSoLuong();
            tongGiaTri += sach.tinhThanhTien();
            tongTienNhap += sach.tinhTongTienNhap();
        }
        System.out.println("Tong so luong sach: " + tongSoLuong);
        System.out.println("Tong gia tri sach: " + tongGiaTri + " VND");
        System.out.println("Tong tien nhap ca lo: " + tongTienNhap + " VND");
    }

    private static void timSach()
    {
        System.out.print("Nhap ma sach can tim: ");
        String ma = sc.nextLine().trim();
        boolean timThay = false;
        for (Sach sach : danhSach)
        {
            if (sach.getMaSach().equalsIgnoreCase(ma))
            {
                sach.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay)
        {
            System.out.println("Khong tim thay sach.");
        }
    }

    private static void menu()
    {
        while (true)
        {
            System.out.println("\n1. Nhap them sach");
            System.out.println("2. Tinh tong so luong va gia tri ca lo");
            System.out.println("3. Tim sach theo ma");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            if (!sc.hasNextLine())
            {
                return;
            }
            int chon = Sach.docSoNguyen(sc);
            switch (chon)
            {
                case 1:
                    nhapThemSach();
                    break;
                case 2:
                    tinhTong();
                    break;
                case 3:
                    timSach();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }

    public static void main(String[] args)
    {
        System.out.println("=== BAI 1 - NHAP SACH VA TINH GIA TRI NHAP KHO ===");
        Sach sach = new Sach();
        try
        {
            sach.nhap(sc);
            danhSach.add(sach);
            System.out.println("\n--- THONG TIN SACH NHAP KHO ---");
            sach.hienThiThongTin();
            menu();
        }
        catch (NoSuchElementException ex)
        {
            System.out.println("\nChua nhap du thong tin sach.");
        }
    }
}
