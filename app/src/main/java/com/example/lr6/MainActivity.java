package com.example.lr6;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    private ListView listView,listView2,listView3;
    private Button button;
    private DBHelper helper;
    private SQLiteDatabase database;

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
        helper=new DBHelper(MainActivity.this);
        database=helper.getReadableDatabase();
        listView=findViewById(R.id.listToys);
        button=findViewById(R.id.toys);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<HashMap<String,String>> toys= new ArrayList<>();
                HashMap<String,String> toy;
                Cursor cursor=database.rawQuery("Select name,description,price From Products Where category_id=1",null);
                cursor.moveToFirst();
                while((!cursor.isAfterLast())){
                    toy=new HashMap<>();
                    toy.put("name",cursor.getString(0));
                    toy.put("description",cursor.getString(1));
                    toy.put("price",cursor.getString(2)+" рублей");
                    toys.add(toy);
                    cursor.moveToNext();
                }
                cursor.close();
                SimpleAdapter adapter=new SimpleAdapter(MainActivity.this,toys, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.Textname,R.id.TextDescription,R.id.TextPrice}
                );
                listView.setAdapter(adapter);
            }
        });
        listView2=findViewById(R.id.listFoods);
        button=findViewById(R.id.foods);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<HashMap<String,String>> foods= new ArrayList<>();
                HashMap<String,String> food;
                Cursor cursor=database.rawQuery("Select name,description,price From Products Where category_id=2",null);
                cursor.moveToFirst();
                while((!cursor.isAfterLast())){
                    food=new HashMap<>();
                    food.put("name",cursor.getString(0));
                    food.put("description",cursor.getString(1));
                    food.put("price",cursor.getString(2)+" рублей");
                    foods.add(food);
                    cursor.moveToNext();
                }
                cursor.close();
                SimpleAdapter adapter=new SimpleAdapter(MainActivity.this,foods, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.Textname,R.id.TextDescription,R.id.TextPrice}
                );
                listView2.setAdapter(adapter);
            }
        });
        listView3=findViewById(R.id.listClothes);
        button=findViewById(R.id.clothes);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<HashMap<String,String>> clothes= new ArrayList<>();
                HashMap<String,String> cloth;
                Cursor cursor=database.rawQuery("Select name,description,price From Products Where category_id=3",null);
                cursor.moveToFirst();
                while((!cursor.isAfterLast())){
                    cloth=new HashMap<>();
                    cloth.put("name",cursor.getString(0));
                    cloth.put("description",cursor.getString(1));
                    cloth.put("price",cursor.getString(2)+" рублей");
                    clothes.add(cloth);
                    cursor.moveToNext();
                }
                cursor.close();
                SimpleAdapter adapter=new SimpleAdapter(MainActivity.this,clothes, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.Textname,R.id.TextDescription,R.id.TextPrice}
                );
                listView3.setAdapter(adapter);
            }
        });

    }
}