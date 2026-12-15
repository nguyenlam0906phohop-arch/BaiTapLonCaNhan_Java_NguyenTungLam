package model;

import java.util.Scanner;

public class TuLockerThongMinh extends TuDo {
    private static final long serialVersionUID = 1L;

    private String maPin;
    private int soLanNhapSai;

    public TuLockerThongMinh() {
        super();
        this.maPin = "0000";
        this.soLanNhapSai = 0;
    }

    public TuLockerThongMinh(String maTu, String viTri, double sucChuaToiDa, String maPin) {
        super(maTu, viTri, sucChuaToiDa);
        this.maPin = maPin;
        this.soLanNhapSai = 0;
    }

    public String getMaPin() {
        return maPin;
    }

    public void setMaPin(String maPin) {
        this.maPin = maPin;
    }

    public int getSoLanNhapSai() {
        return soLanNhapSai;
    }

    public void setSoLanNhapSai(int soLanNhapSai) {
        this.soLanNhapSai = soLanNhapSai;
    }

    @Override
    public boolean moKhoa() {
        System.out.println("-> Cảnh báo: Tủ locker thông minh bắt buộc phải mở bằng mã PIN.");
        return false;
    }

    @Override
    public String layLoaiTu() {
        return "Tủ Locker Thông Minh";
    }

    @Override
    public void baoTriTu() {
        System.out.println("-> Bảo trì tủ locker [" + getMaTu() + "]: Kiểm tra nguồn điện, chốt điện tử và bàn phím PIN.");
    }

    public boolean moKhoaBangPin(String pinNhap) {
        if (kiemTraKhoaCung()) {
            System.out.println("-> BÁO ĐỘNG: Tủ [" + getMaTu() + "] đã bị khóa cứng do nhập sai PIN quá 3 lần!");
            return false;
        }
        if (this.maPin.equals(pinNhap)) {
            setDaKhoa(false);
            this.soLanNhapSai = 0;
            System.out.println("-> Mã PIN chính xác! Chốt điện tử bật ở tủ [" + getMaTu() + "].");
            return true;
        } else {
            this.soLanNhapSai++;
            System.out.println("-> Sai mã PIN lần " + soLanNhapSai + "/3.");
            if (kiemTraKhoaCung()) {
                setDaKhoa(true);
                System.out.println("-> BÁO ĐỘNG: Tủ [" + getMaTu() + "] đã bị khóa cứng!");
            }
            return false;
        }
    }

    public boolean doiMaPin(String pinCu, String pinMoi) {
        if (kiemTraKhoaCung()) {
            System.out.println("-> Lỗi: Tủ đang bị khóa cứng, không thể đổi mã PIN!");
            return false;
        }
        if (pinMoi == null || pinMoi.trim().isEmpty() || pinMoi.contains(";")) {
            System.out.println("-> Lỗi: Mã PIN mới không hợp lệ!");
            return false;
        }
        if (this.maPin.equals(pinCu)) {
            this.maPin = pinMoi.trim();
            System.out.println("-> Đổi mã PIN thành công!");
            return true;
        }
        System.out.println("-> Lỗi: Mã PIN cũ không đúng!");
        return false;
    }

    public boolean kiemTraKhoaCung() {
        return this.soLanNhapSai >= 3;
    }

    @Override
    public void nhapThongTinTu(Scanner sc) throws Exception {
        super.nhapThongTinTu(sc);
        System.out.print("Nhập mã PIN bảo mật: ");
        String pin = sc.nextLine().trim();
        if (pin.isEmpty() || pin.contains(";")) {
            throw new IllegalArgumentException("Mã PIN không được để trống hoặc chứa dấu ';'!");
        }
        this.maPin = pin;
        this.soLanNhapSai = 0;
    }

    @Override
    public void hienThiThongTinTu() {
        super.hienThiThongTinTu();
        System.out.printf("   -> Chi tiết: Số lần nhập sai PIN: %d/3 | Khóa cứng: %s%n",
                soLanNhapSai, kiemTraKhoaCung() ? "Có" : "Không");
    }

    @Override
    public String toFileString() {
        return "LOCKER;" + super.toFileString() + ";" + maPin + ";" + soLanNhapSai;
    }
}
