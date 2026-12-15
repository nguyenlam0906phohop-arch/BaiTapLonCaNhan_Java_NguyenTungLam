package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public interface IAction {
    boolean moKhoa();

    boolean khoaTu();

    String kiemTraTrangThai();

    void baoTriTu();

    boolean kiemTraSucChua(double khoiLuongCanCat) throws Exception;

    void nhapThongTinTu(Scanner sc) throws Exception;

    void hienThiThongTinTu();

    // Chuyen ve Doi tuong TuDo
    String toFileString();

    void save(String filePath, boolean isBinary) throws Exception;

    static void save(List<TuDo> danhSach, String filePath, boolean isBinary) throws Exception {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Đường dẫn file không được để trống!");
        }
        if (danhSach == null) {
            throw new IllegalArgumentException("Danh sách tủ không hợp lệ!");
        }

        if (isBinary) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
                oos.writeObject(new ArrayList<>(danhSach));
            }
        } else {
            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
                for (TuDo tu : danhSach) {
                    bw.write(tu.toFileString());
                    bw.newLine();
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    static List<TuDo> load(String filePath, boolean isBinary) throws Exception {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Đường dẫn file không được để trống!");
        }

        if (isBinary) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                Object obj = ois.readObject();
                if (obj instanceof List<?>) {
                    List<TuDo> ketQua = new ArrayList<>();
                    for (Object item : (List<?>) obj) {
                        if (item instanceof TuDo) {
                            ketQua.add((TuDo) item);
                        }
                    }
                    return ketQua;
                }
                throw new IllegalArgumentException("Dữ liệu trong file nhị phân không phải danh sách tủ!");
            }
        } else {
            List<TuDo> ketQua = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) {
                        continue;
                    }
                    ketQua.add(TuDo.fromFileString(line));
                }
            }
            return ketQua;
        }
    }
}
