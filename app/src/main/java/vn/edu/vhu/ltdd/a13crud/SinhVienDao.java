package vn.edu.vhu.ltdd.a13crud;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
public class SinhVienDao {
    public static final int TEN=0, DIEM=1, MA=2;
    private final DbHelper helper;
    public SinhVienDao(Context c) { helper=new DbHelper(c.getApplicationContext()); }
    private ContentValues values(SinhVien s) {
        ContentValues v=new ContentValues();
        v.put("ma_sv",s.ma); v.put("ho_ten",s.ten); v.put("lop",s.lop);
        v.put("diem",s.diem); v.put("email",s.email); return v;
    }
    public long them(SinhVien s) {
        long id=helper.getWritableDatabase().insert(DbHelper.TABLE,null,values(s));
        if(id!=-1) s.id=id;
        return id;
    }
    public int sua(SinhVien s) {
        return helper.getWritableDatabase().update(DbHelper.TABLE,values(s),"id = ?",new String[]{String.valueOf(s.id)});
    }
    public int xoa(long id) {
        return helper.getWritableDatabase().delete(DbHelper.TABLE,"id = ?",new String[]{String.valueOf(id)});
    }
    public int xoaNhieu(List<Long> ids) {
        SQLiteDatabase db=helper.getWritableDatabase(); int n=0;
        db.beginTransaction();
        try { for(long id:ids) n+=db.delete(DbHelper.TABLE,"id = ?",new String[]{String.valueOf(id)});
            db.setTransactionSuccessful();
        } finally { db.endTransaction(); }
        return n;
    }
    public boolean trungMa(String ma,long id) {
        try(Cursor c=helper.getReadableDatabase().query(DbHelper.TABLE,new String[]{"id"},
            "ma_sv = ? AND id <> ?",new String[]{ma,String.valueOf(id)},null,null,null)) {
            return c.moveToFirst();
        }
    }
    private String order(int sort) {
        if(sort==DIEM) return "diem DESC, ho_ten ASC";
        if(sort==MA) return "ma_sv ASC";
        return "ho_ten COLLATE NOCASE ASC, ma_sv ASC";
    }
    public List<SinhVien> danhSach(String keyword,int sort) {
        String q=keyword==null?"":keyword.trim(), pattern="%"+q+"%";
        String where=q.isEmpty()?null:"ho_ten LIKE ? OR ma_sv LIKE ? OR lop LIKE ?";
        String[] args=q.isEmpty()?null:new String[]{pattern,pattern,pattern};
        List<SinhVien> out=new ArrayList<>();
        try(Cursor c=helper.getReadableDatabase().query(DbHelper.TABLE,
            new String[]{"id","ma_sv","ho_ten","lop","diem","email"},where,args,null,null,order(sort))) {
            while(c.moveToNext()) out.add(new SinhVien(c.getLong(0),c.getString(1),c.getString(2),c.getString(3),c.getDouble(4),c.getString(5)));
        }
        return out;
    }
    public void close() { helper.close(); }
}