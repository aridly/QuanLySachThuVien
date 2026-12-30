package Bai3;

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

    private static String docChuoi(String loiNhac)
    {
        System.out.print(loiNhac);
        return sc.nextLine();
    }

    private static double docSoThuc(String loiNhac)
    {
        System.out.print(loiNhac);
        while (!sc.hasNextDouble())
        {
            sc.nextLine();
            System.out.print("Vui long nhap so: ");
        }
        double so = sc.nextDouble();
        sc.nextLine();
        return so;
    }

    private static void nhapThongTin(Sach sach)
    {
        sach.setTieuDe(docChuoi("Nhap tieu de: "));
        sach.setTacGia(docChuoi("Nhap tac gia: "));
        sach.setNamXuatBan(docSoNguyen("Nhap nam xuat ban: "));
        sach.setDonGia(docSoThuc("Nhap don gia: "));
        sach.setSoLuong(docSoNguyen("Nhap so luong: "));
        sach.setNhaXuatBan(docChuoi("Nhap nha xuat ban: "));

        if (sach instanceof SachGiaoKhoa)
        {
            SachGiaoKhoa sgk = (SachGiaoKhoa)sach;
            sgk.setTinhTrangMoiCu(docChuoi("Nhap tinh trang (moi/cu): "));
        }
        else
        {
            SachThamKhao stk = (SachThamKhao)sach;
            stk.setThue(docSoThuc("Nhap thue (so tien): "));
        }
    }

    private static void themSach()
    {
        int loai = docSoNguyen("Chon 1 (giao khoa) hoac 2 (tham khao): ");
        Sach sach;
        if (loai == 1)
        {
            sach = new SachGiaoKhoa();
        }
        else if (loai == 2)
        {
            sach = new SachThamKhao();
        }
        else
        {
            throw new IllegalArgumentException("Loai sach khong hop le.");
        }
        sach.setMaSach(docChuoi("Nhap ma sach: "));
        nhapThongTin(sach);
        if (dsSach.themSach(sach))
        {
            System.out.println("Them sach thanh cong.");
            System.out.println(sach);
        }
        else
        {
            System.out.println("Ma sach da ton tai, khong the them.");
        }
    }

    private static void capNhatSach()
    {
        Sach sachCu = dsSach.timTheoMa(docChuoi("Nhap ma sach can cap nhat: "));
        System.out.println(sachCu);
        Sach sachMoi;
        if (sachCu instanceof SachGiaoKhoa)
        {
            sachMoi = new SachGiaoKhoa();
        }
        else
        {
            sachMoi = new SachThamKhao();
        }
        sachMoi.setMaSach(sachCu.getMaSach());
        nhapThongTin(sachMoi);
        dsSach.capNhatSach(sachMoi);
        System.out.println("Cap nhat sach thanh cong.");
    }

    private static void xoaSach()
    {
        String maSach = docChuoi("Nhap ma sach can xoa: ");
        dsSach.xoaSach(maSach);
        System.out.println("Xoa sach thanh cong.");
    }

    private static void timSach()
    {
        String maSach = docChuoi("Nhap ma sach can tim: ");
        System.out.println(dsSach.timTheoMa(maSach));
    }

    private static void hienThiMenu()
    {
        System.out.println("\n--- BAI 3 - QUAN LY DANH SACH VA NGOAI LE ---");
        System.out.println("1. Them sach");
        System.out.println("2. Cap nhat sach theo ma");
        System.out.println("3. Xoa sach theo ma");
        System.out.println("4. Tim sach theo ma");
        System.out.println("5. Hien thi danh sach");
        System.out.println("6. Thong ke theo loai va tong tien");
        System.out.println("7. Tinh trung binh don gia sach tham khao");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Sap xep danh sach theo don gia tang dan");
        System.out.println("0. Thoat");
    }

    public static void main(String[] args)
    {
        dsSach.themSach(new SachGiaoKhoa("GK01", "Toan 6", "Nguyen Van An",
                                         2021, 30000, 4, "Giao Duc", "moi"));
        dsSach.themSach(new SachGiaoKhoa("GK02", "Ngu van 7", "Le Thu Ha",
                                         2022, 40000, 3, "Giao Duc", "cu"));
        dsSach.themSach(new SachThamKhao("TK01", "Java co ban", "Tran Minh Nam",
                                         2023, 80000, 2, "Tre", 5000));
        dsSach.themSach(new SachThamKhao("TK02", "Cau truc du lieu", "Pham Van Binh",
                                         2024, 120000, 1, "Giao Duc", 10000));

        while (true)
        {
            hienThiMenu();
            try
            {
                int chon = docSoNguyen("Nhap lua chon: ");
                switch (chon)
                {
                    case 1:
                        themSach();
                        break;
                    case 2:
                        capNhatSach();
                        break;
                    case 3:
                        xoaSach();
                        break;
                    case 4:
                        timSach();
                        break;
                    case 5:
                        dsSach.xuatDanhSach();
                        break;
                    case 6:
                        dsSach.thongKeTheoLoai();
                        break;
                    case 7:
                        System.out.println("Trung binh don gia sach tham khao: "
                                           + dsSach.tinhTrungBinhDonGiaSachThamKhao());
                        break;
                    case 8:
                        dsSach.xuatSGKTheoNXB(docChuoi("Nhap nha xuat ban: "));
                        break;
                    case 9:
                        dsSach.sapXepTheoDonGia();
                        dsSach.xuatDanhSach();
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh.");
                        return;
                    default:
                        System.out.println("Lua chon khong hop le.");
                }
            }
            catch (SachKhongTimThayException ex)
            {
                System.out.println(ex.getMessage());
            }
            catch (IllegalArgumentException ex)
            {
                System.out.println("Du lieu khong hop le: " + ex.getMessage());
            }
            catch (NoSuchElementException ex)
            {
                System.out.println("Da het du lieu nhap.");
                return;
            }
        }
    }
}
