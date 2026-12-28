package com.example.androidversions;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends Activity {
    private boolean newestFirst;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        View root = findViewById(R.id.root);
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            androidx.core.view.WindowCompat.getInsetsController(getWindow(), root)
                    .setAppearanceLightStatusBars(true);
        }
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            if (android.os.Build.VERSION.SDK_INT >= 35) {
                Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                        | WindowInsetsCompat.Type.displayCutout());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            }
            return insets;
        });
        if (state != null) newestFirst = state.getBoolean("newestFirst");
        RecyclerView list = findViewById(R.id.list);
        list.setLayoutManager(new LinearLayoutManager(this));
        VersionAdapter adapter = new VersionAdapter(Catalog.versions(newestFirst));
        list.setAdapter(adapter);
        Button sort = findViewById(R.id.sort);
        sort.setText(newestFirst ? R.string.original : R.string.sort_version);
        sort.setOnClickListener(v -> {
            newestFirst = !newestFirst;
            list.stopScroll();
            adapter.update(Catalog.versions(newestFirst));
            list.scrollToPosition(0);
            sort.setText(newestFirst ? R.string.original : R.string.sort_version);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putBoolean("newestFirst", newestFirst);
        super.onSaveInstanceState(state);
    }
}
