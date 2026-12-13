package BaiThucHanh11;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, int ngay, int thang, int nam,
            double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
        System.out.println("------------------");
    }
}
