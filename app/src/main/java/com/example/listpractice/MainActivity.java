package com.example.listpractice;

import static android.widget.Toast.LENGTH_LONG;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TypedArray names;
    private TypedArray icons;
    private ListView list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Resources res = getResources();
        icons = res.obtainTypedArray(R.array.icons);
        names = res.obtainTypedArray(R.array.browsers);

        list = findViewById(R.id.list);
        ListAdapter adapter = new ListAdapter();
        list.setAdapter(adapter);
    }
    class ListAdapter extends android.widget.BaseAdapter{

        @Override
        public int getCount() {
            return names.length();
        }

        @Override
        public Object getItem(int i) {
            return names.getString(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            try {
                View newView = View.inflate(MainActivity.this, R.layout.list_item, null);
                TextView text = (TextView) newView.findViewById(R.id.item_name);
                ImageView image = (ImageView) newView.findViewById(R.id.item_image);

                text.setText(names.getString(i));
                image.setImageDrawable(icons.getDrawable(i));
                return newView;
            }
            catch (Exception ex) {
                Toast.makeText(MainActivity.this, ex.toString(), LENGTH_LONG).show();
                Log.d("ErrorZ", "onCreate: " + ex.toString());
            }
            return null;
        }
    }
}