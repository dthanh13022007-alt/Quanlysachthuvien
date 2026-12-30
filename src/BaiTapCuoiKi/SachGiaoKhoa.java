package BaiTapCuoiKi;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tieuDe, int namXuatBan,
            double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException("Tinh trang khong duoc de trong!");
        }
        String tt = tinhTrang.trim().toLowerCase();
        if (!tt.equals("moi") && !tt.equals("cu")) {
            throw new IllegalArgumentException("Tinh trang chi duoc la 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tt;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return "SGK;" + super.toFileString() + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + " | Tinh trang: " + tinhTrang
                + " | Thanh tien: " + String.format("%,.0f", tinhThanhTien());
    }
}
