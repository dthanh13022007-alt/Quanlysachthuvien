package BaiTapCuoiKi;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tieuDe, int namXuatBan,
            double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thue khong hop le (phai la so >= 0): " + thue);
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "STK;" + super.toFileString() + ";" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + " | Thue: " + String.format("%,.0f", thue)
                + " | Thanh tien: " + String.format("%,.0f", tinhThanhTien());
    }
}
