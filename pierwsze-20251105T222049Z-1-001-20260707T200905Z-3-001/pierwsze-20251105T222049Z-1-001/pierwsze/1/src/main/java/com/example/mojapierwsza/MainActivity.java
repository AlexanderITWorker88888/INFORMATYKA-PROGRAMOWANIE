package com.example.mojapierwsza;

import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.Intent;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    ArrayList<Map<String, String>> elementy;
    SimpleAdapter adapter;

    static final String id_imie = "IMIE";
    static final String id_nazwisko = "NWSKO";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.i(getLocalClassName(), "onCreate()");

        HashMap<String, String> mapa = new HashMap<>();
        mapa.put(id_imie, "Tomek");
        mapa.put(id_nazwisko, "Grześ");

        elementy = new ArrayList<>();
        elementy.add(mapa);

        SimpleAdapter adapter = new SimpleAdapter(
                this,
                elementy,
                R.layout.moj_element_listy,
                new String[] { id_imie, id_nazwisko },
                new int[] { R.id.list_imie, R.id.list_nazwisko}
        );

        ListView lv = findViewById(R.id.listLista);
        lv.setAdapter(adapter);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String s = adapterView.getItemAtPosition(i).toString();
                Log.i("LIST", String.format("text = %s, i = %d, l = %d", s, i, l));
            }
        });

        Button b = findViewById(R.id.btnDodaj);

        b.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText ei = findViewById(R.id.editImie);
                EditText en = findViewById(R.id.editNazwisko);

                HashMap<String, String> map = new HashMap<>();
                map.put(id_imie, ei.getText().toString());
                map.put(id_nazwisko, en.getText().toString());
                elementy.add(map);
                adapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(getLocalClassName(), "onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(getLocalClassName(), "onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(getLocalClassName(), "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(getLocalClassName(), "onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i(getLocalClassName(), "onRestart()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(getLocalClassName(), "onDestroy()");
    }
}