package model;

import java.util.Scanner;

public interface IAction {
    boolean moKhoa();

    boolean khoaTu();

    String kiemTraTrangThai();

    void baoTriTu();

    boolean kiemTraSucChua(double khoiLuongCanCat) throws Exception;

    void nhapThongTinTu(Scanner sc) throws Exception;

    void hienThiThongTinTu();
}
