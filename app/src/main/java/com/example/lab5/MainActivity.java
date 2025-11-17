package com.example.lab5;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements DataLoader.DataLoadListener {

    EditText txtFilter;
    Button btnReload;
    ListView listView;

    ArrayList<CurrencyRate> allRates = new ArrayList<>();
    ArrayList<String> visibleList = new ArrayList<>();
    ArrayAdapter<String> adapter;

    String URL = "https://www.ecb.europa.eu/stats/eurofxref/eurofxref-daily.xml";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtFilter = findViewById(R.id.txtFilter);
        btnReload = findViewById(R.id.btnReload);
        listView = findViewById(R.id.listViewRates);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, visibleList);
        listView.setAdapter(adapter);

        // Krauname duomenis iškart
        loadData();

        // mygtukas
        btnReload.setOnClickListener(v -> loadData());

        // Filtravimas
        txtFilter.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                filterList(s.toString());
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });
    }

    private void loadData() {
        Toast.makeText(this, "Loading...", Toast.LENGTH_SHORT).show();
        new DataLoader(this).execute(URL);
    }

    private void filterList(String text) {
        visibleList.clear();

        text = text.toLowerCase();

        for (CurrencyRate rate : allRates) {
            if (rate.getCode().toLowerCase().contains(text)) {
                visibleList.add(rate.getCode() + " - " + rate.getRate());
            }
        }

        adapter.notifyDataSetChanged();
    }

    // Gauname duomenis is DataLoader
    @Override
    public void onDataLoaded(ArrayList<CurrencyRate> data) {
        allRates = data;
        filterList(txtFilter.getText().toString());
        Toast.makeText(this, "Done", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onError(String msg) {
        Toast.makeText(this, "Error: " + msg, Toast.LENGTH_LONG).show();
    }
}
