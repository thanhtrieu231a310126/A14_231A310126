package vn.edu.vhu.ltdd.a13crud;
public final class ValidateUtil {
    private ValidateUtil() {}
    public static String kiemTraMaSv(String s) {
        if(s==null||s.trim().isEmpty()) return "Chưa nhập mã sinh viên";
        return s.trim().matches("[0-9]{10}")?null:"Mã sinh viên phải có đúng 10 chữ số";
    }
    public static String kiemTraHoTen(String s) {
        if(s==null||s.trim().isEmpty()) return "Chưa nhập họ tên";
        s=s.trim().replaceAll("\\s+"," ");
        if(!s.contains(" ")) return "Họ tên phải có ít nhất hai từ";
        for(int i=0;i<s.length();i++) if(Character.isDigit(s.charAt(i))) return "Họ tên không được chứa chữ số";
        return null;
    }
    public static String kiemTraEmail(String s) {
        if(s==null||s.trim().isEmpty()) return null;
        return s.trim().matches("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+")?null:"Email không hợp lệ";
    }
    public static String kiemTraDiem(String s) {
        if(s==null||s.trim().isEmpty()) return "Chưa nhập điểm";
        try {
            double d=Double.parseDouble(s.trim().replace(',','.'));
            return Double.isFinite(d)&&d>=0&&d<=10?null:"Điểm phải từ 0 đến 10";
        } catch(NumberFormatException e) { return "Điểm phải là số"; }
    }
}