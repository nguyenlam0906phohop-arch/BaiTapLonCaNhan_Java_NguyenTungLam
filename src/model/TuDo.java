package model;

import java.util.Scanner;

public abstract class TuDo implements IAction {
    private String maTu;
    private String viTri;
    private double sucChuaToiDa;
    private boolean daKhoa;

    public TuDo() {
        this.maTu = "";
        this.viTri = "";
        this.sucChuaToiDa = 0.0;
        this.daKhoa = false;
    }

    public TuDo(String maTu, String viTri, double sucChuaToiDa) {
        this.maTu = maTu;
        this.viTri = viTri;
        this.sucChuaToiDa = sucChuaToiDa;
        this.daKhoa = true;
    }

    public String getMaTu() {
        return maTu;
    }

    public void setMaTu(String maTu) {
        this.maTu = maTu;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public double getSucChuaToiDa() {
        return sucChuaToiDa;
    }

    public void setSucChuaToiDa(double sucChuaToiDa) {
        this.sucChuaToiDa = sucChuaToiDa;
    }

    public boolean getDaKhoa() {
        return daKhoa;
    }

    public void setDaKhoa(boolean daKhoa) {
        this.daKhoa = daKhoa;
    }

    @Override
    public abstract boolean moKhoa();

    public abstract String layLoaiTu();

    @Override
    public abstract void baoTriTu();

    @Override
    public boolean khoaTu() {
        this.daKhoa = true;
        System.out.println("-> Tủ [" + maTu + "] đã được khóa an toàn.");
        return true;
    }

    @Override
    public String kiemTraTrangThai() {
        return String.format("Tủ [%s] | Loại: %s | Vị trí: %s | Sức chứa tối đa: %.2f kg | Trạng thái: %s",
                maTu, layLoaiTu(), viTri, sucChuaToiDa, daKhoa ? "ĐANG KHÓA" : "ĐANG MỞ");
    }

    @Override
    public boolean kiemTraSucChua(double khoiLuongCanCat) throws Exception {
        if (khoiLuongCanCat <= 0) {
            throw new IllegalArgumentException("Khối lượng cần kiểm tra phải lớn hơn 0!");
        }
        return khoiLuongCanCat <= sucChuaToiDa;
    }

    @Override
    public void nhapThongTinTu(Scanner sc) throws Exception {
        System.out.print("Nhập mã tủ: ");
        String ma = sc.nextLine().trim();
        if (ma.isEmpty()) {
            throw new IllegalArgumentException("Mã tủ không được để trống!");
        }
        this.maTu = ma;

        System.out.print("Nhập vị trí đặt tủ: ");
        String vt = sc.nextLine().trim();
        if (vt.isEmpty()) {
            throw new IllegalArgumentException("Vị trí đặt tủ không được để trống!");
        }
        this.viTri = vt;

        System.out.print("Nhập sức chứa tối đa (kg): ");
        double sucChua = sc.nextDouble();
        sc.nextLine();
        if (sucChua <= 0) {
            throw new IllegalArgumentException("Sức chứa tối đa phải lớn hơn 0!");
        }
        this.sucChuaToiDa = sucChua;

        System.out.print("Trạng thái khóa ban đầu (1: Đang khóa, 0: Đang mở): ");
        String luaChon = sc.nextLine().trim();
        if ("1".equals(luaChon) || "true".equalsIgnoreCase(luaChon)) {
            this.daKhoa = true;
        } else if ("0".equals(luaChon) || "false".equalsIgnoreCase(luaChon)) {
            this.daKhoa = false;
        } else {
            throw new IllegalArgumentException("Trạng thái khóa chỉ được nhập 1 hoặc 0!");
        }
    }

    @Override
    public void hienThiThongTinTu() {
        System.out.println(kiemTraTrangThai());
    }
}
