package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvAndroidVersions;
    private Button btnSort;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private boolean isSortedAlphabetically = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvAndroidVersions = findViewById(R.id.rvAndroidVersions);
        btnSort = findViewById(R.id.btnSort);

        rvAndroidVersions.setLayoutManager(new LinearLayoutManager(this));

        versionList = createAndroidVersions();

        // البداية: ترتيب أبجدي (A - Z)
        sortAlphabetically();
        btnSort.setText("Sorted: Code Name (A-Z)");

        adapter = new AndroidVersionAdapter(versionList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Snackbar.make(rvAndroidVersions, message, Snackbar.LENGTH_SHORT).show();
        });

        rvAndroidVersions.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (isSortedAlphabetically) {
                // التبديل إلى ترتيب تنازلي حسب رقم الإصدار (من الأعلى للأقل)
                sortByVersionDescending();
                btnSort.setText("Sorted: Version (Desc)");
                isSortedAlphabetically = false;
            } else {
                // التبديل إلى ترتيب أبجدي حسب الاسم (A - Z)
                sortAlphabetically();
                btnSort.setText("Sorted: Code Name (A-Z)");
                isSortedAlphabetically = true;
            }
            adapter.notifyDataSetChanged();
        });
    }

    private void sortAlphabetically() {
        Collections.sort(versionList, Comparator.comparing(
                AndroidVersion::getCodeName,
                String.CASE_INSENSITIVE_ORDER
        ));
    }

    private void sortByVersionDescending() {
        Collections.sort(versionList, (a, b) ->
                Double.compare(extractVersionNumber(b.getVersion()), extractVersionNumber(a.getVersion())));
    }

    private double extractVersionNumber(String versionText) {
        try {
            String firstPart = versionText.split("–")[0].split("-")[0].trim();
            return Double.parseDouble(firstPart);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private List<AndroidVersion> createAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();

        list.add(new AndroidVersion(R.drawable.a12, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.a6, "Éclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(R.drawable.a7, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(R.drawable.a8, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(R.drawable.a9, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(R.drawable.a10, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(R.drawable.a11, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(R.drawable.a1, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(R.drawable.a2, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(R.drawable.a3, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(R.drawable.a4, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(R.drawable.a5, "Oreo", "8.0 – 8.1"));

        return list;
    }
}
