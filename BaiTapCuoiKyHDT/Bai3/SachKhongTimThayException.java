package Bai3;

public class SachKhongTimThayException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    public SachKhongTimThayException(String maSach)
    {
        super("Khong tim thay sach co ma: " + maSach);
    }
}
