import java.time.LocalDate;
import java.util.ArrayList;

public class DSSach
{
    private final ArrayList<Sach> danhSach = new ArrayList<Sach>();

    public boolean themSach(Sach sach)
    {
        if (sach == null)
        {
            throw new IllegalArgumentException("Thong tin sach khong hop le.");
        }
        sach.kiemTraDayDu();
        for (Sach s : danhSach)
        {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach()))
            {
                return false;
            }
        }
        danhSach.add(sach);
        return true;
    }

    public boolean themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                            LocalDate ngayNhap, double donGia, int soLuong,
                            String nhaXuatBan, String tinhTrangMoiCu)
    {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                                           donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
        sgk.setNgayNhap(ngayNhap);
        return themSach(sgk);
    }

    public boolean themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                            LocalDate ngayNhap, double donGia, int soLuong,
                            String nhaXuatBan, double thue)
    {
        SachThamKhao stk = new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                                           donGia, soLuong, nhaXuatBan, thue);
        stk.setNgayNhap(ngayNhap);
        return themSach(stk);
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

    public void thongKeTheoLoai()
    {
        int demSGK = 0;
        long tongSoLuongSGK = 0;
        double tongTienSGK = 0;
        int demSTK = 0;
        long tongSoLuongSTK = 0;
        double tongTienSTK = 0;

        for (Sach sach : danhSach)
        {
            double thanhTien = sach.tinhThanhTien();
            if (sach instanceof SachGiaoKhoa)
            {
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
    }

    public double tinhTongTienTatCaSach()
    {
        double tongTien = 0;
        for (Sach sach : danhSach)
        {
            tongTien += sach.tinhThanhTien();
        }
        return tongTien;
    }

    public void trungBinhDonGiaSTK()
    {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach sach : danhSach)
        {
            if (sach instanceof SachThamKhao)
            {
                tongDonGia += sach.getDonGia();
                dem++;
            }
        }
        if (dem == 0)
        {
            System.out.println("Chua co sach tham khao.");
        }
        else
        {
            System.out.println("Trung binh don gia sach tham khao: " + tongDonGia / dem);
        }
    }

    public void xuatSGKTheoNXB(String nhaXuatBan)
    {
        boolean timThay = false;
        for (Sach sach : danhSach)
        {
            if (sach instanceof SachGiaoKhoa
                && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan.trim()))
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
