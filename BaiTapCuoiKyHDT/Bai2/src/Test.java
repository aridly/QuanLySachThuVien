import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Test
{
    private static final Scanner sc = new Scanner(System.in);
    private static final DSSach dsSach = new DSSach();

    private static int docSoNguyen(String loiNhac)
    {
        System.out.print(loiNhac);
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

    private static void nhapDanhSach()
    {
        int n = docSoNguyen("Nhap so dau sach: ");
        if (n <= 0)
        {
            System.out.println("So dau sach phai lon hon 0.");
            return;
        }

        int daThem = 0;
        while (daThem < n)
        {
            System.out.println("\nNhap sach thu " + (daThem + 1));
            int loai = docSoNguyen("Chon 1 (giao khoa), 2 (tham khao) hoac 0 (dung nhap): ");
            Sach sach;
            if (loai == 0)
            {
                break;
            }
            else if (loai == 1)
            {
                sach = new SachGiaoKhoa();
            }
            else if (loai == 2)
            {
                sach = new SachThamKhao();
            }
            else
            {
                System.out.println("Loai sach khong hop le.");
                continue;
            }

            try
            {
                sach.nhap(sc);
                if (dsSach.themSach(sach))
                {
                    daThem++;
                }
                else
                {
                    System.out.println("Ma sach da ton tai. Hay nhap lai.");
                }
            }
            catch (NumberFormatException ex)
            {
                System.out.println("Du lieu so khong hop le. Hay nhap lai sach nay.");
            }
            catch (IllegalArgumentException ex)
            {
                System.out.println(ex.getMessage());
            }
        }
        System.out.println("Da them " + daThem + " dau sach.");
    }

    private static void themSachMau()
    {
        int dem = 0;
        Sach sgk = new SachGiaoKhoa("GK01", "Toan 6", "Nguyen Van An", 2021, 30000, 4, "Giao Duc");
        sgk.setNgayNhap(LocalDate.of(2024, 8, 12));
        if (dsSach.themSach(sgk))
        {
            dem++;
        }
        if (dsSach.themSach("GK02", "Ngu van 7", "Le Thu Ha", 2022,
                            LocalDate.of(2024, 8, 15), 40000, 3, "Giao Duc", "cu"))
        {
            dem++;
        }
        if (dsSach.themSach("TK01", "Java co ban", "Tran Minh Nam", 2023,
                            LocalDate.of(2024, 9, 20), 80000, 2, "Tre", 5000))
        {
            dem++;
        }
        if (dsSach.themSach("TK02", "Cau truc du lieu", "Pham Van Binh", 2024,
                            LocalDate.of(2024, 9, 24), 120000, 1, "Giao Duc", 10000))
        {
            dem++;
        }
        System.out.println("Da them " + dem + " dau sach mau. Bo qua ma da co.");
    }

    private static void hienThiMenu()
    {
        System.out.println("\n--- BAI 2 - KE THUA VA DA HINH ---");
        System.out.println("1. Nhap danh sach sach");
        System.out.println("2. Xuat danh sach sach");
        System.out.println("3. Thong ke va tinh tong thanh tien tung loai");
        System.out.println("4. Trung binh cong don gia sach tham khao");
        System.out.println("5. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("6. Tinh tong tien tat ca sach");
        System.out.println("7. Them 4 dau sach mau");
        System.out.println("0. Thoat");
    }

    public static void main(String[] args)
    {
        try
        {
            int chon;
            do
            {
                hienThiMenu();
                chon = docSoNguyen("Nhap lua chon: ");
                switch (chon)
                {
                    case 1:
                        nhapDanhSach();
                        break;
                    case 2:
                        dsSach.xuatDanhSach();
                        break;
                    case 3:
                        dsSach.thongKeTheoLoai();
                        break;
                    case 4:
                        dsSach.trungBinhDonGiaSTK();
                        break;
                    case 5:
                        System.out.print("Nhap nha xuat ban: ");
                        dsSach.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 6:
                        System.out.println("Tong tien tat ca sach: " + dsSach.tinhTongTienTatCaSach());
                        break;
                    case 7:
                        themSachMau();
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le.");
                }
            }
            while (chon != 0);
        }
        catch (NoSuchElementException ex)
        {
            System.out.println("Da het du lieu nhap.");
        }
    }
}
