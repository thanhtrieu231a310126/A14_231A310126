# Lab A14 – Kiểm thử và đóng gói ứng dụng

**Môn:** INT4211 – Lập trình trên các thiết bị di động
**Họ tên:** Nguyễn Thị Thanh Triều · **MSSV:** 231A310126 · **Lớp:** [VHU-261] LTDD

Ứng dụng quản lý sinh viên tiếp nối A13.

## Nội dung

- `DiemUtil` và `ValidateUtil` chứa logic Java thuần, tách khỏi Activity.
- 25 hàm JUnit trong `app/src/test/java` (DiemUtilTest 15 ca, ValidateUtilTest 10 ca), đủ ca thường, giá trị biên, rỗng/null và ca ném ngoại lệ.
- `FormActivity` dùng lớp kiểm tra dữ liệu và ghi Logcat với TAG `A14_231A310126`.
- Bản release bật R8 + thu gọn tài nguyên: APK giảm từ 17664 xuống 14172 byte (19,77%) trước khi ký.
- APK release đã ký bằng kho khóa RSA 2048 (alias `khoa-phat-hanh`), `versionCode 3`, `versionName 3.0`.

## Chạy kiểm thử

Mở dự án bằng Android Studio với JDK 17 trở lên và Android SDK 35. Trên Windows chạy `gradlew.bat testDebugUnitTest`.

## Ký bản release

Tạo `keystore.properties` ở thư mục gốc dự án (đã nằm trong `.gitignore`, cùng `*.jks`):

```properties
storeFile=../doan-int4211.jks
storePassword=...
keyAlias=khoa-phat-hanh
keyPassword=...
```

Rồi chạy `gradlew.bat assembleRelease`. Không commit tệp `keystore.properties` hay tệp `.jks` lên Git.
