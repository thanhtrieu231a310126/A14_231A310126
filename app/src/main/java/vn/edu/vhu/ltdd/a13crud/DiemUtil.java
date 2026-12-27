package vn.edu.vhu.ltdd.a13crud;
import java.util.List;
public final class DiemUtil {
    private DiemUtil() {}
    public static double trungBinhCoTrongSo(double[] diem,double[] trongSo) {
        if(diem==null||trongSo==null||diem.length==0||diem.length!=trongSo.length)
            throw new IllegalArgumentException("Mảng phải có cùng độ dài và khác rỗng");
        double tu=0,mau=0;
        for(int i=0;i<diem.length;i++) {
            if(!Double.isFinite(diem[i])||!Double.isFinite(trongSo[i])||trongSo[i]<0)
                throw new IllegalArgumentException("Điểm hoặc trọng số không hợp lệ");
            tu+=diem[i]*trongSo[i]; mau+=trongSo[i];
        }
        if(mau==0||!Double.isFinite(tu)||!Double.isFinite(mau)) throw new IllegalArgumentException("Tổng trọng số không hợp lệ");
        return Math.round(tu/mau*100)/100.0;
    }
    public static String xepLoai(double d) {
        if(!Double.isFinite(d)||d<0||d>10) throw new IllegalArgumentException("Điểm ngoài khoảng 0–10");
        if(d>=9) return "Xuất sắc";
        if(d>=8) return "Giỏi";
        if(d>=7) return "Khá";
        if(d>=5) return "Trung bình";
        return "Yếu";
    }
    public static int demDat(List<Double> ds) {
        int n=0;
        if(ds!=null) for(Double d:ds) if(d!=null&&Double.isFinite(d)&&d>=5&&d<=10) n++;
        return n;
    }
    public static double tiLeDat(List<Double> ds) {
        if(ds==null||ds.isEmpty()) return 0;
        return Math.round(demDat(ds)*1000.0/ds.size())/10.0;
    }
}