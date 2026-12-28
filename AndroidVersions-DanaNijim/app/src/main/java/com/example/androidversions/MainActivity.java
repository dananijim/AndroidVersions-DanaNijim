package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versionList = new ArrayList<>();
    private VersionAdapter adapter;
    private Button btnSort;

    // 0: Version Asc (default), 1: Alphabetical A-Z, 2: Version Desc
    private int sortMode = 0;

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

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        btnSort = findViewById(R.id.btnSort);

        loadVersions();

        adapter = new VersionAdapter(versionList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            sortMode = (sortMode + 1) % 3;
            applySort();
        });
    }

    private void loadVersions() {
        versionList.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 – 2.1"));
        versionList.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ice_cream_sandwich, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.jelly_bean, "Jelly Bean", "4.1 – 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 – 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1"));
    }

    private void applySort() {
        if (sortMode == 1) {
            Collator collator = Collator.getInstance(Locale.ENGLISH);
            collator.setStrength(Collator.PRIMARY);
            Collections.sort(versionList, (a, b) -> collator.compare(a.getCodeName(), b.getCodeName()));
            btnSort.setText("Sort: Version ↓");
        } else if (sortMode == 2) {
            Collections.sort(versionList, (a, b) -> Double.compare(parseVersion(b.getVersion()), parseVersion(a.getVersion())));
            btnSort.setText("Sort: Version ↑");
        } else {
            Collections.sort(versionList, (a, b) -> Double.compare(parseVersion(a.getVersion()), parseVersion(b.getVersion())));
            btnSort.setText("Sort: A-Z");
        }

        adapter.updateData(versionList);
    }

    private double parseVersion(String versionText) {
        String firstPart = versionText.split("[^0-9.]")[0];
        try {
            return Double.parseDouble(firstPart);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}