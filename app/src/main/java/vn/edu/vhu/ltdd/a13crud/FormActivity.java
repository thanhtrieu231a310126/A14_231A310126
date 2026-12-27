package vn.edu.vhu.ltdd.a13crud;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
public class FormActivity extends Activity {
    private static final String TAG="A14_231A310126";
    private EditText ma,ten,lop,diem,email;
    private SinhVienDao dao;
    private SinhVien current;
    public static Intent open(Activity a,SinhVien s) {
        Intent i=new Intent(a,FormActivity.class);
        if(s!=null) i.putExtra("student",s);
        return i;
    }
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); setContentView(R.layout.form);
        dao=new SinhVienDao(this);
        ma=findViewById(R.id.ma); ten=findViewById(R.id.ten); lop=findViewById(R.id.lop);
        diem=findViewById(R.id.diem); email=findViewById(R.id.email);
        current=(SinhVien)getIntent().getSerializableExtra("student");
        TextView title=findViewById(R.id.formTitle); Button save=findViewById(R.id.save);
        if(current!=null) {
            title.setText(R.string.edit); save.setText(R.string.update);
            ma.setText(current.ma); ten.setText(current.ten); lop.setText(current.lop);
            diem.setText(String.valueOf(current.diem)); email.setText(current.email);
        }
        save.setOnClickListener(v->save());
    }
    private String read(EditText e) { return e.getText().toString().trim(); }
    private boolean required(EditText e) {
        if(read(e).isEmpty()) { e.setError(getString(R.string.required)); e.requestFocus(); return false; }
        return true;
    }
    private void error(EditText field,String message) {
        field.setError(message); field.requestFocus();
        if(BuildConfig.DEBUG) Log.w(TAG,"Dữ liệu nhập chưa hợp lệ");
    }
    private void save() {
        String err=ValidateUtil.kiemTraMaSv(read(ma));
        if(err!=null) { error(ma,err); return; }
        err=ValidateUtil.kiemTraHoTen(read(ten));
        if(err!=null) { error(ten,err); return; }
        if(!required(lop)) return;
        err=ValidateUtil.kiemTraDiem(read(diem));
        if(err!=null) { error(diem,err); return; }
        double d=Double.parseDouble(read(diem).replace(',','.'));
        String em=read(email);
        err=ValidateUtil.kiemTraEmail(em);
        if(err!=null) { error(email,err); return; }
        if(BuildConfig.DEBUG) Log.d(TAG,"Form hợp lệ");
        long id=current==null?-1:current.id;
        if(dao.trungMa(read(ma),id)) { ma.setError(getString(R.string.duplicate)); ma.requestFocus(); return; }
        SinhVien s=new SinhVien(id,read(ma),read(ten),read(lop),d,em.isEmpty()?null:em);
        if(current==null ? dao.them(s)==-1 : dao.sua(s)==0) {
            Log.e(TAG,"Không lưu được bản ghi"); ma.setError(getString(R.string.failed)); return;
        }
        setResult(RESULT_OK); finish();
    }
    @Override protected void onDestroy() { dao.close(); super.onDestroy(); }
}