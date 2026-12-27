package vn.edu.vhu.ltdd.a13crud;
import org.junit.Test;
import static org.junit.Assert.*;
public class ValidateUtilTest {
    @Test public void validCode() { assertNull(ValidateUtil.kiemTraMaSv("2201234567")); }
    @Test public void invalidCode() { assertNotNull(ValidateUtil.kiemTraMaSv(null)); assertNotNull(ValidateUtil.kiemTraMaSv("123")); assertNotNull(ValidateUtil.kiemTraMaSv("abcdefghij")); }
    @Test public void validName() { assertNull(ValidateUtil.kiemTraHoTen("Nguyễn Văn A")); }
    @Test public void invalidName() { assertNotNull(ValidateUtil.kiemTraHoTen(" ")); assertNotNull(ValidateUtil.kiemTraHoTen("An")); assertNotNull(ValidateUtil.kiemTraHoTen("An 1")); }
    @Test public void optionalEmail() { assertNull(ValidateUtil.kiemTraEmail(null)); assertNull(ValidateUtil.kiemTraEmail("")); }
    @Test public void validEmail() { assertNull(ValidateUtil.kiemTraEmail("a@example.com")); }
    @Test public void invalidEmail() { assertNotNull(ValidateUtil.kiemTraEmail("a@b")); assertNotNull(ValidateUtil.kiemTraEmail("@example.com")); }
    @Test public void scoreBoundaries() { assertNull(ValidateUtil.kiemTraDiem("0")); assertNull(ValidateUtil.kiemTraDiem("10")); }
    @Test public void scoreDecimal() { assertNull(ValidateUtil.kiemTraDiem("8,5")); }
    @Test public void scoreInvalid() { assertNotNull(ValidateUtil.kiemTraDiem(null)); assertNotNull(ValidateUtil.kiemTraDiem("tám")); assertNotNull(ValidateUtil.kiemTraDiem("11")); assertNotNull(ValidateUtil.kiemTraDiem("-1")); assertNotNull(ValidateUtil.kiemTraDiem("NaN")); }
}