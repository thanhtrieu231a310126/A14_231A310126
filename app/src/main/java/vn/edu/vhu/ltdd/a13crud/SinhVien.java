package vn.edu.vhu.ltdd.a13crud;
import java.io.Serializable;
public class SinhVien implements Serializable {
    public long id;
    public String ma, ten, lop, email;
    public double diem;
    public SinhVien(long id, String ma, String ten, String lop, double diem, String email) {
        this.id=id; this.ma=ma; this.ten=ten; this.lop=lop; this.diem=diem; this.email=email;
    }
}