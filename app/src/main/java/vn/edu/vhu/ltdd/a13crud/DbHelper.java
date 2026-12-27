package vn.edu.vhu.ltdd.a13crud;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DbHelper extends SQLiteOpenHelper {
    public static final int DB_VERSION=2;
    public static final String TABLE="sinh_vien";
    public DbHelper(Context context) { super(context,"quanlysv.db",null,DB_VERSION); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE sinh_vien (id INTEGER PRIMARY KEY AUTOINCREMENT, ma_sv TEXT NOT NULL UNIQUE, ho_ten TEXT NOT NULL, lop TEXT NOT NULL, diem REAL NOT NULL CHECK(diem BETWEEN 0 AND 10), email TEXT)");
        db.execSQL("INSERT INTO sinh_vien (ma_sv,ho_ten,lop,diem,email) VALUES ('2201234567','Nguyễn Văn A','CNTT K22',8.5,'a.nv@vhu.edu.vn'),('2201234568','Trần Thị B','CNTT K22',7,NULL),('2201234569','Lê Văn C','CNTT K23',9.2,NULL)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion) {
        if(oldVersion<2) db.execSQL("ALTER TABLE sinh_vien ADD COLUMN email TEXT");
    }
}