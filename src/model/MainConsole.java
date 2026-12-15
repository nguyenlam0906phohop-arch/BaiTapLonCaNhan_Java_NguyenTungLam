package model;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainConsole {
    private final Management management;
    private final Scanner scanner;

    public MainConsole() {
        this.management = new Management();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        while (true) {
            hienThiMenu();
            String chon = scanner.nextLine().trim();

            try {
                switch (chon) {
                    case "1":
                        management.nhapMoiDanhSach(scanner);
                        break;
                    case "2":
                        management.themPhanTu(scanner);
                        break;
                    case "3":
                        System.out.print("Nhập mã tủ cần xóa: ");
                        String maXoa = scanner.nextLine().trim();
                        management.xoaPhanTu(maXoa);
                        break;
                    case "4":
                        management.inDanhSach();
                        break;
                    case "5": {
                        boolean isBinary = chonDinhDangFile();
                        System.out.print("Nhập đường dẫn / tên file cần ghi: ");
                        String path = scanner.nextLine().trim();
                        management.ghiDanhSachRaFile(path, isBinary);
                        break;
                    }
                    case "6": {
                        boolean isBinary = chonDinhDangFile();
                        System.out.print("Nhập đường dẫn / tên file cần tải: ");
                        String path = scanner.nextLine().trim();
                        management.taiDanhSachTuFile(path, isBinary);
                        break;
                    }
                    case "7": {
                        TuDo tu = nhapMaVaTimTu();
                        if (tu != null) {
                            if (tu instanceof TuLockerThongMinh) {
                                System.out.print("Nhập mã PIN để mở tủ: ");
                                String pin = scanner.nextLine().trim();
                                ((TuLockerThongMinh) tu).moKhoaBangPin(pin);
                            } else {
                                tu.moKhoa();
                            }
                        }
                        break;
                    }
                    case "8": {
                        TuDo tu = nhapMaVaTimTu();
                        if (tu != null) {
                            if (tu instanceof TuLockerThongMinh) {
                                System.out.print("Nhập mã PIN cũ: ");
                                String pinCu = scanner.nextLine().trim();
                                System.out.print("Nhập mã PIN mới: ");
                                String pinMoi = scanner.nextLine().trim();
                                ((TuLockerThongMinh) tu).doiMaPin(pinCu, pinMoi);
                            } else {
                                System.out.println("-> Loại tủ này không hỗ trợ bảo mật bằng mã PIN.");
                            }
                        }
                        break;
                    }
                    case "9": {
                        TuDo tu = nhapMaVaTimTu();
                        if (tu != null) {
                            tu.khoaTu();
                        }
                        break;
                    }
                    case "10": {
                        TuDo tu = nhapMaVaTimTu();
                        if (tu != null) {
                            tu.baoTriTu();
                        }
                        break;
                    }
                    case "11": {
                        TuDo tu = nhapMaVaTimTu();
                        if (tu != null) {
                            System.out.print("Nhập khối lượng cần kiểm tra (kg): ");
                            double khoiLuong = scanner.nextDouble();
                            scanner.nextLine();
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
                        scanner.close();
                        return;
                    default:
                        System.out.println("-> Lựa chọn không hợp lệ!");
                }
            } catch (InputMismatchException e) {
                System.out.println("-> Lỗi nhập liệu: Vui lòng nhập đúng định dạng số!");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("-> Dữ liệu không hợp lệ: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("-> Lỗi đọc/ghi file: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("-> Lỗi định dạng đối tượng trong file nhị phân: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("-> Đã xảy ra lỗi: " + e.getMessage());
            }
        }
    }

    private void hienThiMenu() {
        System.out.println("\n===== QUẢN LÝ TỦ ĐỒ (MAIN CONSOLE) =====");
        System.out.println("1. Nhập mới danh sách tủ");
        System.out.println("2. Thêm phần tử vào danh sách");
        System.out.println("3. Xóa phần tử trong danh sách");
        System.out.println("4. In danh sách ra màn hình");
        System.out.println("5. Ghi danh sách ra file (nhị phân / văn bản)");
        System.out.println("6. Tải danh sách từ file (nhị phân / văn bản)");
        System.out.println("7. Mở khóa tủ theo mã tủ");
        System.out.println("8. Đổi mã PIN (Tủ Locker Thông Minh)");
        System.out.println("9. Khóa tủ theo mã tủ");
        System.out.println("10. Bảo trì tủ theo mã tủ");
        System.out.println("11. Kiểm tra sức chứa tủ theo mã tủ");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    private boolean chonDinhDangFile() {
        System.out.print("Chọn định dạng file (1: Nhị phân, 2: Văn bản): ");
        String loai = scanner.nextLine().trim();
        if ("1".equals(loai)) {
            return true;
        } else if ("2".equals(loai)) {
            return false;
        }
        throw new IllegalArgumentException("Định dạng file không hợp lệ (chỉ chọn 1 hoặc 2)!");
    }

    private TuDo nhapMaVaTimTu() {
        System.out.print("Nhập mã tủ cần thao tác: ");
        String ma = scanner.nextLine().trim();
        TuDo tu = management.timTheoMa(ma);
        if (tu == null) {
            System.out.println("-> Không tìm thấy tủ có mã: " + ma);
        }
        return tu;
    }

    public static void main(String[] args) {
        new MainConsole().run();
    }
}
