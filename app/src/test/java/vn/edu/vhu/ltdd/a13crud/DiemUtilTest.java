package vn.edu.vhu.ltdd.a13crud;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.Collections;
public class DiemUtilTest {
    @Test public void weightedNormal() { assertEquals(6.6,DiemUtil.trungBinhCoTrongSo(new double[]{8,6},new double[]{.3,.7}),.001); }
    @Test public void weightedUnnormalized() { assertEquals(7.5,DiemUtil.trungBinhCoTrongSo(new double[]{10,0},new double[]{3,1}),.001); }
    @Test public void weightedNull() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(null,new double[]{1})); }
    @Test public void weightedEmpty() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(new double[]{},new double[]{})); }
    @Test public void weightedLength() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(new double[]{5},new double[]{1,2})); }
    @Test public void weightedZero() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(new double[]{5},new double[]{0})); }
    @Test public void weightedNegative() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(new double[]{5},new double[]{-1})); }
    @Test public void weightedNaN() { assertThrows(IllegalArgumentException.class,()->DiemUtil.trungBinhCoTrongSo(new double[]{Double.NaN},new double[]{1})); }
    @Test public void classificationBoundaries() {
        assertEquals("Xuất sắc",DiemUtil.xepLoai(9)); assertEquals("Giỏi",DiemUtil.xepLoai(8));
        assertEquals("Khá",DiemUtil.xepLoai(7)); assertEquals("Trung bình",DiemUtil.xepLoai(5));
        assertEquals("Yếu",DiemUtil.xepLoai(4.99)); assertEquals("Yếu",DiemUtil.xepLoai(0));
        assertEquals("Xuất sắc",DiemUtil.xepLoai(10));
    }
    @Test public void classificationInvalid() {
        assertThrows(IllegalArgumentException.class,()->DiemUtil.xepLoai(-.1));
        assertThrows(IllegalArgumentException.class,()->DiemUtil.xepLoai(10.1));
        assertThrows(IllegalArgumentException.class,()->DiemUtil.xepLoai(Double.NaN));
    }
    @Test public void countSkipsNull() { assertEquals(2,DiemUtil.demDat(Arrays.asList(8.0,null,4.0,5.0))); }
    @Test public void countNull() { assertEquals(0,DiemUtil.demDat(null)); }
    @Test public void rateFraction() { assertEquals(33.3,DiemUtil.tiLeDat(Arrays.asList(8.0,4.0,4.0)),.001); }
    @Test public void rateEmpty() { assertEquals(0,DiemUtil.tiLeDat(Collections.emptyList()),.001); }
    @Test public void rateNull() { assertEquals(0,DiemUtil.tiLeDat(null),.001); }
}