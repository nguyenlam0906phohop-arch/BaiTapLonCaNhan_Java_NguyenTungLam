package app;

import model.IAction;
import model.TuDo;
import model.TuLockerThongMinh;
import model.TuQuanAoTruyenThong;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<TuDo> danhSachTu = new ArrayList<>();

        while (true) {
            System.out.println("\n===== QUẢN LÝ TỦ ĐỒ =====");
            System.out.println("1. Thêm Tủ Locker Thông Minh (nhập từ bàn phím)");
            System.out.println("2. Thêm Tủ Quần Áo Truyền Thống (nhập từ bàn phím)");
            System.out.println("3. Xuất danh sách tất cả các tủ");
            System.out.println("4. Mở khóa tủ theo mã tủ");
            System.out.println("5. Đổi mã PIN (Tủ Locker Thông Minh)");
            System.out.println("6. Khóa tủ theo mã tủ");
            System.out.println("7. Bảo trì tủ theo mã tủ");
            System.out.println("8. Kiểm tra sức chứa tủ theo mã tủ");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String chon = sc.nextLine().trim();
            try {
                switch (chon) {
                    case "1": {
                        TuLockerThongMinh tuLocker = new TuLockerThongMinh();
                        tuLocker.nhapThongTinTu(sc);
                        danhSachTu.add(tuLocker);
                        System.out.println("-> Đã thêm Tủ Locker Thông Minh thành công!");
                        break;
                    }
                    case "2": {
                        TuQuanAoTruyenThong tuQuanAo = new TuQuanAoTruyenThong();
                        tuQuanAo.nhapThongTinTu(sc);
                        danhSachTu.add(tuQuanAo);
                        System.out.println("-> Đã thêm Tủ Quần Áo Truyền Thống thành công!");
                        break;
                    }
                    case "3": {
                        if (danhSachTu.isEmpty()) {
                            System.out.println("-> Danh sách tủ đang trống.");
                        } else {
                            System.out.println("\n--- DANH SÁCH TỦ ĐỒ ---");
                            for (IAction tu : danhSachTu) {
                                tu.hienThiThongTinTu();
                            }
                        }
                        break;
                    }
                    case "4": {
                        TuDo tu = timTuTheoMa(danhSachTu, sc);
                        if (tu != null) {
                            if (tu instanceof TuLockerThongMinh) {
                                System.out.print("Nhập mã PIN để mở tủ: ");
                                String pin = sc.nextLine().trim();
                                ((TuLockerThongMinh) tu).moKhoaBangPin(pin);
                            } else {
                                tu.moKhoa();
                            }
                        }
                        break;
                    }
                    case "5": {
                        TuDo tu = timTuTheoMa(danhSachTu, sc);
                        if (tu != null) {
                            if (tu instanceof TuLockerThongMinh) {
                                System.out.print("Nhập mã PIN cũ: ");
                                String pinCu = sc.nextLine().trim();
                                System.out.print("Nhập mã PIN mới: ");
                                String pinMoi = sc.nextLine().trim();
                                ((TuLockerThongMinh) tu).doiMaPin(pinCu, pinMoi);
                            } else {
                                System.out.println("-> Loại tủ này không hỗ trợ bảo mật bằng mã PIN.");
                            }
                        }
                        break;
                    }
                    case "6": {
                        TuDo tu = timTuTheoMa(danhSachTu, sc);
                        if (tu != null) {
                            tu.khoaTu();
                        }
                        break;
                    }
                    case "7": {
                        TuDo tu = timTuTheoMa(danhSachTu, sc);
                        if (tu != null) {
                            tu.baoTriTu();
                        }
                        break;
                    }
                    case "8": {
                        TuDo tu = timTuTheoMa(danhSachTu, sc);
                        if (tu != null) {
                            System.out.print("Nhập khối lượng cần kiểm tra (kg): ");
                            double khoiLuong = sc.nextDouble();
                            sc.nextLine();
                            if (tu.kiemTraSucChua(khoiLuong)) {
                                System.out.println("-> Đạt yêu cầu: Tủ [" + tu.getMaTu() + "] chứa được " + khoiLuong + " kg.");
                            } else {
                                System.out.println("-> Quá tải: Vượt quá sức chứa tối đa (" + tu.getSucChuaToiDa() + " kg).");
                            }
                        }
                        break;
                    }
                    case "0":
                        System.out.println("Đã thoát chương trình.");
                        sc.close();
                        return;
                    default:
                        System.out.println("-> Lựa chọn không hợp lệ!");
                }
            } catch (InputMismatchException e) {
                System.out.println("-> Lỗi nhập liệu: Vui lòng nhập đúng định dạng số!");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("-> Dữ liệu không hợp lệ: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("-> Đã xảy ra lỗi: " + e.getMessage());
            }
        }
    }

    private static TuDo timTuTheoMa(List<TuDo> danhSachTu, Scanner sc) {
        System.out.print("Nhập mã tủ cần thao tác: ");
        String ma = sc.nextLine().trim();
        for (TuDo tu : danhSachTu) {
            if (tu.getMaTu().equalsIgnoreCase(ma)) {
                return tu;
            }
        }
        System.out.println("-> Không tìm thấy tủ có mã: " + ma);
        return null;
    }
}
