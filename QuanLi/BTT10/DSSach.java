import java.util.ArrayList;
import java.util.Scanner;

public class DSSach
{
    private ArrayList<Sach> danhSach;

    public DSSach()
    {
        danhSach = new ArrayList<Sach>();
    }

    public ArrayList<Sach> getDanhSach()
    {
        return danhSach;
    }

    public Sach timTheoMa(String maSach)
    {
        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s.getMaSach().equalsIgnoreCase(maSach))
            {
                return s;
            }
        }
        return null;
    }

    public boolean themSach(Sach sach)
    {
        if (sach == null || timTheoMa(sach.getMaSach()) != null)
        {
            return false;
        }
        sach.tinhThanhTien();
        danhSach.add(sach);
        return true;
    }

    public boolean xoaSach(String maSach)
    {
        for (int i = 0; i < danhSach.size(); i++)
        {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(maSach))
            {
                danhSach.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean capNhatSach(String maSach, Scanner sc)
    {
        Sach s = timTheoMa(maSach);
        if (s == null)
        {
            return false;
        }

        System.out.println("Nhap thong tin moi cho sach co ma " + maSach + ":");
        s.nhapThongTinCapNhat(sc);
        return true;
    }

    public void xuatDanhSach()
    {
        if (danhSach.isEmpty())
        {
            System.out.println("Danh sach sach dang rong.");
            return;
        }

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            if (s instanceof SachGiaoKhoa)
            {
                System.out.println("\n--- Sach giao khoa ---");
            }
            else if (s instanceof SachThamKhao)
            {
                System.out.println("\n--- Sach tham khao ---");
            }
            s.xuat();
        }
    }

    public void thongKeTheoLoai()
    {
        int demSGK = 0;
        int tongSoLuongSGK = 0;
        double tongTienSGK = 0;

        int demSTK = 0;
        int tongSoLuongSTK = 0;
        double tongTienSTK = 0;

        for (int i = 0; i < danhSach.size(); i++)
        {
            Sach s = danhSach.get(i);
            double thanhTien = s.tinhThanhTien();

            if (s instanceof SachGiaoKhoa)
            {
                demSGK++;
                tongSoLuongSGK += s.getSoLuong();
                tongTienSGK += thanhTien;
            }
            else if (s instanceof SachThamKhao)
            {
                demSTK++;
                tongSoLuongSTK += s.getSoLuong();
                tongTienSTK += thanhTien;
            }
        }

        System.out.println("\n===== THONG KE THEO LOAI SACH =====");
        System.out.println("1. Sach giao khoa:");
        System.out.println("   - So dau sach: " + demSGK);
        System.out.println("   - Tong so luong: " + tongSoLuongSGK);
        System.out.println("   - Tong thanh tien: " + tongTienSGK);

        System.out.println("2. Sach tham khao:");
        System.out.println("   - So dau sach: " + demSTK);
        System.out.println("   - Tong so luong: " + tongSoLuongSTK);
        System.out.println("   - Tong thanh tien: " + tongTienSTK);
    }

    public double tinhTongTienTatCaSach()
    {
        double tongTien = 0;
        for (int i = 0; i < danhSach.size(); i++)
        {
            tongTien += danhSach.get(i).tinhThanhTien();
        }
        return tongTien;
    }
}
