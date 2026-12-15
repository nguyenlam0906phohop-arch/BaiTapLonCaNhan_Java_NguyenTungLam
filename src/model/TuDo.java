package model;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public abstract class TuDo implements IAction, Serializable {
    private static final long serialVersionUID = 1L;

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
        if (ma.isEmpty() || ma.contains(";")) {
            throw new IllegalArgumentException("Mã tủ không được để trống hoặc chứa dấu ';'!");
        }
        this.maTu = ma;

        System.out.print("Nhập vị trí đặt tủ: ");
        String vt = sc.nextLine().trim();
        if (vt.isEmpty() || vt.contains(";")) {
            throw new IllegalArgumentException("Vị trí đặt tủ không được để trống hoặc chứa dấu ';'!");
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

    @Override
    public String toFileString() {
        return maTu + ";" + viTri + ";" + sucChuaToiDa + ";" + daKhoa;
    }

    /**
     * Ghi thông tin của đối tượng tủ hiện tại (this) ra file nhị phân hoặc file văn bản.
     * Mọi ngoại lệ (sai đường dẫn, lỗi I/O) được ném ra qua throws để nơi gọi (MainConsole) xử lý.
     */
    @Override
    public void save(String filePath, boolean isBinary) throws Exception {
        // 1. Kiểm tra tính hợp lệ của đường dẫn file trước khi mở luồng ghi
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Đường dẫn file không được để trống!");
        }

        if (isBinary) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
                oos.writeObject(this);
            }
        } else {
            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
                bw.write(toFileString());
                bw.newLine();
            }
        }
    }

    public static TuDo fromFileString(String line) throws Exception {
        String[] parts = line.split(";", -1);
        if (parts.length < 5) {
            throw new IllegalArgumentException("Dòng dữ liệu không đúng định dạng: " + line);
        }
        String loai = parts[0].trim();
        String maTu = parts[1].trim();
        String viTri = parts[2].trim();
        double sucChua = Double.parseDouble(parts[3].trim());
        boolean daKhoa = Boolean.parseBoolean(parts[4].trim());

        if ("LOCKER".equalsIgnoreCase(loai)) {
            if (parts.length < 7) {
                throw new IllegalArgumentException("Thiếu dữ liệu Tủ Locker: " + line);
            }
            String maPin = parts[5].trim();
            int soLanSai = Integer.parseInt(parts[6].trim());
            TuLockerThongMinh locker = new TuLockerThongMinh(maTu, viTri, sucChua, maPin);
            locker.setDaKhoa(daKhoa);
            locker.setSoLanNhapSai(soLanSai);
            return locker;
        } else if ("QUANAO".equalsIgnoreCase(loai)) {
            if (parts.length < 8) {
                throw new IllegalArgumentException("Thiếu dữ liệu Tủ Quần Áo: " + line);
            }
            int soNganTreo = Integer.parseInt(parts[5].trim());
            int soNganKeo = Integer.parseInt(parts[6].trim());
            boolean coGuong = Boolean.parseBoolean(parts[7].trim());
            TuQuanAoTruyenThong quanAo = new TuQuanAoTruyenThong(
                    maTu, viTri, sucChua, soNganTreo, soNganKeo, coGuong);
            quanAo.setDaKhoa(daKhoa);
            return quanAo;
        } else {
            throw new IllegalArgumentException("Loại tủ không xác định trong file: " + loai);
        }
    }
}
