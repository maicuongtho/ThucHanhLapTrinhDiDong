package hn001.baithuchanhtinhbmi;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listViewDSTinh;
    ArrayList<String> dsTenTinh = new ArrayList<String>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dsTenTinh.add("Thanh Hoa");
        dsTenTinh.add("Ha Noi");
        dsTenTinh.add("Khanh Hoa");

        ArrayAdapter<String> ad = new ArrayAdapter<String>(
                                                    this,
                                                    android.R.layout.simple_list_item_1,
                                                    dsTenTinh
                                                    );
        // Tim
        listViewDSTinh= findViewById(R.id.lvDanhSachTinh);
        listViewDSTinh.setAdapter(ad);
        


    }
}