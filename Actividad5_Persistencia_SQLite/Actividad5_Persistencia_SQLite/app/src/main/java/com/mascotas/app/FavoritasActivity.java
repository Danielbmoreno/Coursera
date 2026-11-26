package com.mascotas.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class FavoritasActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_favoritas);
        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);   // botón para subir

        RecyclerView rv = findViewById(R.id.rvFavoritas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new MascotaAdaptador(new BaseDatos(this).ultimas5(), null));
    }

    @Override public boolean onSupportNavigateUp() { finish(); return true; }
}
