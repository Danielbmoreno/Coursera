package com.mascotas.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        setSupportActionBar(findViewById(R.id.toolbar));

        RecyclerView rv = findViewById(R.id.rvMascotas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new MascotaAdaptador(DataSet.todas(), m -> {}));
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_favoritas) {
            startActivity(new Intent(this, FavoritasActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
