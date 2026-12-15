package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Management implements IManagement {
    private List<TuDo> danhSachTu;

    public Management() {
        this.danhSachTu = new ArrayList<>();
    }

    public Management(List<TuDo> danhSachTu) {
        this.danhSachTu = (danhSachTu != null) ? new ArrayList<>(danhSachTu) : new ArrayList<>();
    }

    @Override
    public void nhapMoiDanhSach(Scanner sc) throws Exception {
        System.out.print("Nhập số lượng tủ muốn tạo mới: ");
        int soLuong = sc.nextInt();
        sc.nextLine();
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng tủ không được âm!");
        }

        List<TuDo> danhSachMoi = new ArrayList<>();
        for (int i = 0; i < soLuong; i++) {
            System.out.println("\n--- Nhập tủ thứ " + (i + 1) + "/" + soLuong + " ---");
            TuDo tu = taoVaNhapTu(sc);
            for (TuDo daCo : danhSachMoi) {
                if (daCo.getMaTu().equalsIgnoreCase(tu.getMaTu())) {
                    throw new IllegalArgumentException("Mã tủ [" + tu.getMaTu() + "] bị trùng trong danh sách mới!");
                }
            }
            danhSachMoi.add(tu);
        }
        this.danhSachTu = danhSachMoi;
        System.out.println("-> Đã nhập mới danh sách gồm " + this.danhSachTu.size() + " tủ.");
    }

    @Override
    public void themPhanTu(Scanner sc) throws Exception {
        TuDo tu = taoVaNhapTu(sc);
        themPhanTu(tu);
    }

    @Override
    public void themPhanTu(TuDo tu) throws Exception {
        if (tu == null) {
            throw new IllegalArgumentException("Đối tượng tủ không được null!");
        }
        if (timTheoMa(tu.getMaTu()) != null) {
            throw new IllegalArgumentException("Mã tủ [" + tu.getMaTu() + "] đã tồn tại trong danh sách!");
        }
        this.danhSachTu.add(tu);
        System.out.println("-> Đã thêm tủ [" + tu.getMaTu() + "] vào danh sách.");
    }

    @Override
    public boolean xoaPhanTu(String maTu) throws Exception {
        if (maTu == null || maTu.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã tủ cần xóa không được để trống!");
        }
        for (int i = 0; i < danhSachTu.size(); i++) {
            if (danhSachTu.get(i).getMaTu().equalsIgnoreCase(maTu.trim())) {
                danhSachTu.remove(i);
                System.out.println("-> Đã xóa tủ có mã [" + maTu.trim() + "].");
                return true;
            }
        }
        System.out.println("-> Không tìm thấy tủ có mã [" + maTu.trim() + "] để xóa.");
        return false;
    }

    @Override
    public void inDanhSach() {
        if (danhSachTu.isEmpty()) {
            System.out.println("-> Danh sách tủ hiện đang trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH TỦ ĐỒ (" + danhSachTu.size() + " tủ) ---");
        for (int i = 0; i < danhSachTu.size(); i++) {
            System.out.print((i + 1) + ". ");
            danhSachTu.get(i).hienThiThongTinTu();
        }
    }

    @Override
    public void ghiDanhSachRaFile(String filePath, boolean isBinary) throws Exception {
        IAction.save(danhSachTu, filePath, isBinary);
        System.out.println("-> Đã ghi " + danhSachTu.size() + " tủ ra file "
                + (isBinary ? "nhị phân" : "văn bản") + ": " + filePath);
    }

    @Override
    public void taiDanhSachTuFile(String filePath, boolean isBinary) throws Exception {
        List<TuDo> duLieuDoc = IAction.load(filePath, isBinary);
        this.danhSachTu = duLieuDoc;
        System.out.println("-> Đã tải " + danhSachTu.size() + " tủ từ file "
                + (isBinary ? "nhị phân" : "văn bản") + ": " + filePath);
    }

    @Override
    public TuDo timTheoMa(String maTu) {
        if (maTu == null) {
            return null;
        }
        for (TuDo tu : danhSachTu) {
            if (tu.getMaTu().equalsIgnoreCase(maTu.trim())) {
                return tu;
            }
        }
        return null;
    }

    @Override
    public List<TuDo> getDanhSachTu() {
        return danhSachTu;
    }

    private TuDo taoVaNhapTu(Scanner sc) throws Exception {
        System.out.print("Chọn loại tủ (1: Tủ Locker Thông Minh, 2: Tủ Quần Áo Truyền Thống): ");
        String loai = sc.nextLine().trim();
        TuDo tu;
        if ("1".equals(loai)) {
            tu = new TuLockerThongMinh();
        } else if ("2".equals(loai)) {
            tu = new TuQuanAoTruyenThong();
        } else {
            throw new IllegalArgumentException("Loại tủ không hợp lệ (chỉ chọn 1 hoặc 2)!");
        }
        tu.nhapThongTinTu(sc);
        return tu;
    }
}
