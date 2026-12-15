package model;

import java.util.Scanner;

public class TuQuanAoTruyenThong extends TuDo {
    private static final long serialVersionUID = 1L;

    private int soNganTreo;
    private int soNganKeo;
    private boolean coGuong;

    public TuQuanAoTruyenThong() {
        super();
        this.soNganTreo = 0;
        this.soNganKeo = 0;
        this.coGuong = false;
    }

    public TuQuanAoTruyenThong(String maTu, String viTri, double sucChuaToiDa,
                               int soNganTreo, int soNganKeo, boolean coGuong) {
        super(maTu, viTri, sucChuaToiDa);
        this.soNganTreo = soNganTreo;
        this.soNganKeo = soNganKeo;
        this.coGuong = coGuong;
    }

    public int getSoNganTreo() {
        return soNganTreo;
    }

    public void setSoNganTreo(int soNganTreo) {
        this.soNganTreo = soNganTreo;
    }

    public int getSoNganKeo() {
        return soNganKeo;
    }

    public void setSoNganKeo(int soNganKeo) {
        this.soNganKeo = soNganKeo;
    }

    public boolean getCoGuong() {
        return coGuong;
    }

    public void setCoGuong(boolean coGuong) {
        this.coGuong = coGuong;
    }

    @Override
    public boolean moKhoa() {
        setDaKhoa(false);
        System.out.println("-> Mở cánh tủ quần áo [" + getMaTu() + "] bằng tay nắm.");
        return true;
    }

    @Override
    public String layLoaiTu() {
        return "Tủ Quần Áo Truyền Thống";
    }

    @Override
    public void baoTriTu() {
        System.out.println("-> Bảo trì tủ quần áo [" + getMaTu() + "]: Lau gỗ, tra dầu bản lề ngăn kéo"
                + (coGuong ? " và vệ sinh gương." : "."));
    }

    @Override
    public void nhapThongTinTu(Scanner sc) throws Exception {
        super.nhapThongTinTu(sc);

        System.out.print("Nhập số ngăn treo: ");
        int treo = sc.nextInt();
        sc.nextLine();
        if (treo < 0) {
            throw new IllegalArgumentException("Số ngăn treo không được âm!");
        }
        this.soNganTreo = treo;

        System.out.print("Nhập số ngăn kéo: ");
        int keo = sc.nextInt();
        sc.nextLine();
        if (keo < 0) {
            throw new IllegalArgumentException("Số ngăn kéo không được âm!");
        }
        this.soNganKeo = keo;

        System.out.print("Tủ có gương không? (1: Có, 0: Không): ");
        String luaChon = sc.nextLine().trim();
        if ("1".equals(luaChon) || "true".equalsIgnoreCase(luaChon)) {
            this.coGuong = true;
        } else if ("0".equals(luaChon) || "false".equalsIgnoreCase(luaChon)) {
            this.coGuong = false;
        } else {
            throw new IllegalArgumentException("Lựa chọn có gương chỉ được nhập 1 hoặc 0!");
        }
    }

    @Override
    public void hienThiThongTinTu() {
        super.hienThiThongTinTu();
        System.out.printf("   -> Chi tiết: Số ngăn treo: %d | Số ngăn kéo: %d | Có gương: %s%n",
                soNganTreo, soNganKeo, coGuong ? "Có" : "Không");
    }

    @Override
    public String toFileString() {
        return "QUANAO;" + super.toFileString() + ";" + soNganTreo + ";" + soNganKeo + ";" + coGuong;
    }
}
