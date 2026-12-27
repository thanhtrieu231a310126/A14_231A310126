package vn.edu.vhu.ltdd.a13crud;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
public class MainActivity extends Activity {
    private SinhVienDao dao;
    private ListView list;
    private TextView count,empty;
    private List<SinhVien> rows=new ArrayList<>();
    private String query="";
    private int sort=SinhVienDao.TEN;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); setContentView(R.layout.main);
        dao=new SinhVienDao(this);
        if(state!=null) { sort=state.getInt("sort"); query=state.getString("query",""); }
        list=findViewById(R.id.list); count=findViewById(R.id.count); empty=findViewById(R.id.empty);
        findViewById(R.id.add).setOnClickListener(v->open(null));
        list.setOnItemClickListener((p,v,pos,id)->open(rows.get(pos)));
        list.setOnItemLongClickListener((p,v,pos,id)->{ confirmDelete(rows.get(pos)); return true; });
        reload();
    }
    private void open(SinhVien s) { startActivityForResult(FormActivity.open(this,s),1); }
    @Override protected void onActivityResult(int request,int result,Intent data) {
        super.onActivityResult(request,result,data);
        if(request==1&&result==RESULT_OK) { reload(); toast(getString(R.string.saved)); }
        if(request==2&&result==RESULT_OK&&data!=null&&data.getData()!=null) export(data);
    }
    private void toast(String s) { Toast.makeText(this,s,Toast.LENGTH_SHORT).show(); }
    private void reload() {
        rows=dao.danhSach(query,sort);
        List<String> labels=new ArrayList<>();
        for(SinhVien s:rows) labels.add(s.ten+"  ·  "+s.ma+"\n"+s.lop+"  ·  "+String.format(Locale.US,"%.1f",s.diem)+(s.email==null?"":"  ·  "+s.email));
        list.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,labels));
        empty.setText(query.isEmpty()?R.string.empty:R.string.no_results);
        empty.setVisibility(rows.isEmpty()?View.VISIBLE:View.GONE);
        List<SinhVien> all=dao.danhSach("",sort);
        List<Double> scores=new ArrayList<>();
        for(SinhVien sv:all) scores.add(sv.diem);
        count.setText(String.format(Locale.US,"Tổng: %d · Hiển thị: %d · Tỉ lệ đạt: %.1f%%",all.size(),rows.size(),DiemUtil.tiLeDat(scores)));
    }
    private void confirmDelete(SinhVien s) {
        new AlertDialog.Builder(this).setTitle(R.string.delete).setMessage("Xóa "+s.ten+"?")
            .setNegativeButton(R.string.cancel,null).setPositiveButton(R.string.delete,(d,w)->{
                if(dao.xoa(s.id)==0) { toast(getString(R.string.missing)); return; }
                reload();
                new AlertDialog.Builder(this).setMessage("Đã xóa "+s.ten)
                    .setPositiveButton(R.string.undo,(a,b)->{
                        s.id=-1;
                        if(dao.them(s)==-1) toast(getString(R.string.duplicate));
                        reload();
                    }).setNegativeButton("Đóng",null).show();
            }).show();
    }
    @Override public boolean onCreateOptionsMenu(Menu menu) {
        SearchView search=new SearchView(this); search.setQueryHint(getString(R.string.search));
        MenuItem item=menu.add("Tìm kiếm").setActionView(search);
        item.setIcon(android.R.drawable.ic_menu_search);
        item.setShowAsAction(MenuItem.SHOW_AS_ACTION_IF_ROOM|MenuItem.SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW);
        search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            public boolean onQueryTextSubmit(String s) { return false; }
            public boolean onQueryTextChange(String s) { query=s; reload(); return true; }
        });
        if(!query.isEmpty()) { item.expandActionView(); search.setQuery(query,false); }
        menu.add(0,10,0,R.string.sort_name); menu.add(0,11,1,R.string.sort_score);
        menu.add(0,12,2,R.string.sort_code); menu.add(0,13,3,R.string.delete_all); menu.add(0,14,4,R.string.export);
        return true;
    }
    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id=item.getItemId();
        if(id>=10&&id<=12) { sort=id-10; reload(); return true; }
        if(id==13) {
            List<SinhVien> all=dao.danhSach("",sort);
            new AlertDialog.Builder(this).setTitle(R.string.delete_all).setMessage("Xóa toàn bộ "+all.size()+" sinh viên?")
                .setNegativeButton(R.string.cancel,null).setPositiveButton(R.string.delete,(d,w)->{
                    List<Long> ids=new ArrayList<>(); for(SinhVien s:all) ids.add(s.id);
                    dao.xoaNhieu(ids); reload();
                }).show(); return true;
        }
        if(id==14) {
            Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("text/csv").addCategory(Intent.CATEGORY_OPENABLE)
                .putExtra(Intent.EXTRA_TITLE,"sinh_vien.csv");
            startActivityForResult(i,2); return true;
        }
        return super.onOptionsItemSelected(item);
    }
    private String csv(String s) { return "\""+(s==null?"":s.replace("\"","\"\""))+"\""; }
    private void export(Intent data) {
        try(OutputStream stream=getContentResolver().openOutputStream(data.getData());
            OutputStreamWriter writer=new OutputStreamWriter(stream,StandardCharsets.UTF_8)) {
            writer.write("\uFEFFMa,Ho ten,Lop,Diem,Email\r\n");
            for(SinhVien s:dao.danhSach("",sort))
                writer.write(csv(s.ma)+","+csv(s.ten)+","+csv(s.lop)+","+s.diem+","+csv(s.email)+"\r\n");
            toast("Đã xuất CSV");
        } catch(Exception e) { toast(getString(R.string.failed)); }
    }
    @Override protected void onSaveInstanceState(Bundle b) { super.onSaveInstanceState(b); b.putInt("sort",sort); b.putString("query",query); }
    @Override protected void onDestroy() { dao.close(); super.onDestroy(); }
}