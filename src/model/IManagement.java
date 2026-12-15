package model;

import java.util.List;
import java.util.Scanner;

public interface IManagement {
    void nhapMoiDanhSach(Scanner sc) throws Exception;

    void themPhanTu(Scanner sc) throws Exception;

    void themPhanTu(TuDo tu) throws Exception;

    boolean xoaPhanTu(String maTu) throws Exception;

    void inDanhSach();

    void ghiDanhSachRaFile(String filePath, boolean isBinary) throws Exception;

    void taiDanhSachTuFile(String filePath, boolean isBinary) throws Exception;

    TuDo timTheoMa(String maTu);

    List<TuDo> getDanhSachTu();
}
