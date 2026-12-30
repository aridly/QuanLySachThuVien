package Bai3;

import java.util.ArrayList;

public class DSSach
{
    private final ArrayList<Sach> danhSach = new ArrayList<Sach>();

    private int timViTri(String maSach)
    {
        if (maSach == null || maSach.trim().isEmpty())
        {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        maSach = maSach.trim();
        for (int i = 0; i < danhSach.size(); i++)
        {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(maSach))
            {
                return i;
            }
        }
        return -1;
    }

    public Sach timTheoMa(String maSach)
    {
        int viTri = timViTri(maSach);
        if (viTri == -1)
        {
            throw new SachKhongTimThayException(maSach);
        }
        return danhSach.get(viTri);
    }

    public boolean themSach(Sach sach)
    {
        if (sach == null)
        {
            throw new IllegalArgumentException("Thong tin sach khong hop le.");
        }
        sach.kiemTraDayDu();
        if (timViTri(sach.getMaSach()) != -1)
        {
            return false;
        }
        danhSach.add(sach);
        return true;
    }

    public boolean xoaSach(String maSach)
    {
        Sach sach = timTheoMa(maSach);
        return danhSach.remove(sach);
    }

    public void capNhatSach(Sach sachMoi)
    {
        if (sachMoi == null)
        {
            throw new IllegalArgumentException("Thong tin sach khong hop le.");
        }
        sachMoi.kiemTraDayDu();
        int viTri = timViTri(sachMoi.getMaSach());
        if (viTri == -1)
        {
            throw new SachKhongTimThayException(sachMoi.getMaSach());
        }
        danhSach.set(viTri, sachMoi);
    }

    public void xuatDanhSach()
    {
        if (danhSach.isEmpty())
        {
            System.out.println("Danh sach sach dang rong.");
            return;
        }
        for (Sach sach : danhSach)
        {
            System.out.println(sach);
            System.out.println("------------------------------");
        }
    }

    public void sapXepTheoDonGia()
    {
        for (int i = 0; i < danhSach.size() - 1; i++)
        {
            for (int j = 0; j < danhSach.size() - 1 - i; j++)
            {
                if (danhSach.get(j).getDonGia() > danhSach.get(j + 1).getDonGia())
                {
                    Sach tam = danhSach.get(j);
                    danhSach.set(j, danhSach.get(j + 1));
                    danhSach.set(j + 1, tam);
                }
            }
        }
    }

    public void thongKeTheoLoai()
    {
        int soLuongLonNhat = 0;
        double tongGiaTri = 0;
        int demSGKCu = 0;
        long soCuonSGKCu = 0;
        int demSGK = 0;
        long tongSoLuongSGK = 0;
        double tongTienSGK = 0;
        int demSTK = 0;
        long tongSoLuongSTK = 0;
        double tongTienSTK = 0;

        for (Sach sach : danhSach)
        {
            if (sach.getSoLuong() > soLuongLonNhat)
            {
                soLuongLonNhat = sach.getSoLuong();
            }
            tongGiaTri += sach.getDonGia() * sach.getSoLuong();
            double thanhTien = sach.tinhThanhTien();
            if (sach instanceof SachGiaoKhoa)
            {
                SachGiaoKhoa sgk = (SachGiaoKhoa)sach;
                if ("cu".equals(sgk.getTinhTrangMoiCu()))
                {
                    demSGKCu++;
                    soCuonSGKCu += sgk.getSoLuong();
                }
                demSGK++;
                tongSoLuongSGK += sach.getSoLuong();
                tongTienSGK += thanhTien;
            }
            else if (sach instanceof SachThamKhao)
            {
                demSTK++;
                tongSoLuongSTK += sach.getSoLuong();
                tongTienSTK += thanhTien;
            }
        }

        System.out.println("\n===== THONG KE THEO LOAI SACH =====");
        System.out.println("Sach giao khoa: " + demSGK + " dau sach, tong so luong = "
                           + tongSoLuongSGK + ", tong thanh tien = " + tongTienSGK);
        System.out.println("Sach tham khao: " + demSTK + " dau sach, tong so luong = "
                           + tongSoLuongSTK + ", tong thanh tien = " + tongTienSTK);
        System.out.println("Sach giao khoa cu: " + demSGKCu + " dau sach, " + soCuonSGKCu + " cuon");
        System.out.println("Tong so luong sach: " + (tongSoLuongSGK + tongSoLuongSTK));
        if (!danhSach.isEmpty())
        {
            System.out.println("So luong lon nhat cua mot dau sach: " + soLuongLonNhat);
        }
        System.out.println("Tong gia tri theo don gia (chua giam gia, chua thue): " + tongGiaTri);
        System.out.println("Tong tien tat ca sach: " + (tongTienSGK + tongTienSTK));
    }

    public double tinhTrungBinhDonGiaSachThamKhao()
    {
        double tongDonGia = 0;
        int soSach = 0;
        for (Sach sach : danhSach)
        {
            if (sach instanceof SachThamKhao)
            {
                tongDonGia += sach.getDonGia();
                soSach++;
            }
        }
        if (soSach == 0)
        {
            return 0;
        }
        return tongDonGia / soSach;
    }

    public void xuatSGKTheoNXB(String nhaXuatBan)
    {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty())
        {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong.");
        }
        nhaXuatBan = nhaXuatBan.trim();
        boolean timThay = false;
        for (Sach sach : danhSach)
        {
            if (sach instanceof SachGiaoKhoa && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan))
            {
                System.out.println(sach);
                System.out.println("------------------------------");
                timThay = true;
            }
        }
        if (!timThay)
        {
            System.out.println("Khong co sach giao khoa cua nha xuat ban nay.");
        }
    }
}
