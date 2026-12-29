package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.text.BidiFormatter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerVersions;
    private Button btnSort;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private boolean isSortedByName = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerVersions = findViewById(R.id.recyclerVersions);
        btnSort = findViewById(R.id.btnSort);

        versionList = createAndroidVersions();
        BidiFormatter bidi = BidiFormatter.getInstance();

        adapter = new AndroidVersionAdapter(versionList, (item, position) -> {
            String safeVersion = bidi.unicodeWrap(item.getVersionNumber());
            Toast.makeText(
                    this,
                    item.getName() + " (" + safeVersion + ")",
                    Toast.LENGTH_SHORT
            ).show();
        });

        recyclerVersions.setLayoutManager(new LinearLayoutManager(this));
        recyclerVersions.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (!isSortedByName) {
                Collections.sort(versionList, Comparator.comparing(AndroidVersion::getName));
                btnSort.setText("Default Order");
                isSortedByName = true;
            } else {
                versionList.clear();
                versionList.addAll(createAndroidVersions());
                btnSort.setText("Sort (A–Z)");
                isSortedByName = false;
            }
            adapter.notifyDataSetChanged();
        });
    }

    private List<AndroidVersion> createAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion("Donut", "1.6", R.drawable.ic_donut));
        list.add(new AndroidVersion("Éclair", "2.0–2.1", R.drawable.ic_eclair));
        list.add(new AndroidVersion("Froyo", "2.2–2.2.3", R.drawable.ic_froyo));
        list.add(new AndroidVersion("Gingerbread", "2.3–2.3.7", R.drawable.ic_gingerbread));
        list.add(new AndroidVersion("Honeycomb", "3.0–3.2.6", R.drawable.ic_honeycomb));
        list.add(new AndroidVersion("Ice Cream Sandwich", "4.0–4.0.4", R.drawable.ic_ice_cream_sandwich));
        list.add(new AndroidVersion("Jelly Bean", "4.1–4.3.1", R.drawable.ic_jelly_bean));
        list.add(new AndroidVersion("KitKat", "4.4–4.4.4", R.drawable.ic_kitkat));
        list.add(new AndroidVersion("Lollipop", "5.0–5.1.1", R.drawable.ic_lollipop));
        list.add(new AndroidVersion("Marshmallow", "6.0–6.0.1", R.drawable.ic_marshmallow));
        list.add(new AndroidVersion("Nougat", "7.0–7.1.2", R.drawable.ic_nougat));
        list.add(new AndroidVersion("Oreo", "8.0–8.1", R.drawable.ic_oreo));
        return list;
    }
}