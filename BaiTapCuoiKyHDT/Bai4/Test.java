package Bai4;

import java.io.File;
import java.io.IOException;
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
        sach.setNgayNhap(Sach.docNgayNhap(docChuoi("Nhap ngay nhap (dd/MM/yyyy): ")));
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
        System.out.println("\n--- BAI 4 - QUAN LY SACH VA DOC GHI FILE ---");
        System.out.println("1. Them sach");
        System.out.println("2. Cap nhat sach theo ma");
        System.out.println("3. Xoa sach theo ma");
        System.out.println("4. Tim sach theo ma");
        System.out.println("5. Hien thi danh sach");
        System.out.println("6. Thong ke theo loai va tong tien");
        System.out.println("7. Tinh trung binh don gia sach tham khao");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Ghi danh sach vao SACH.TXT");
        System.out.println("10. Doc danh sach tu SACH.TXT");
        System.out.println("11. Sap xep danh sach theo don gia tang dan");
        System.out.println("0. Thoat (chon 9 truoc khi thoat de luu thay doi)");
    }

    public static void main(String[] args)
    {
        String tenFile = "SACH.TXT";
        if (new File("Bai4").isDirectory())
        {
            tenFile = "Bai4/SACH.TXT";
        }
        File file = new File(tenFile);
        if (file.exists())
        {
            try
            {
                System.out.println("Da doc " + dsSach.docFile(tenFile)
                                   + " sach tu " + tenFile + ".");
            }
            catch (IOException ex)
            {
                System.out.println("Khong the doc " + tenFile + ": " + ex.getMessage());
            }
        }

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
                        dsSach.ghiFile(tenFile);
                        System.out.println("Da ghi du lieu vao " + tenFile + ".");
                        break;
                    case 10:
                        System.out.println("Da doc " + dsSach.docFile(tenFile)
                                           + " sach tu " + tenFile + ".");
                        break;
                    case 11:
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
            catch (IOException ex)
            {
                System.out.println("Loi doc/ghi file: " + ex.getMessage());
            }
            catch (NoSuchElementException ex)
            {
                System.out.println("Da het du lieu nhap.");
                return;
            }
        }
    }
}
