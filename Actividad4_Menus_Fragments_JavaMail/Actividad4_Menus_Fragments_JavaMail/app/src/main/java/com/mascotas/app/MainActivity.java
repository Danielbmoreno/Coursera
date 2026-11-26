package com.mascotas.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        setSupportActionBar(findViewById(R.id.toolbar));

        ViewPager2 vp = findViewById(R.id.viewPager);
        vp.setAdapter(new FragmentStateAdapter(this) {
            @NonNull @Override public Fragment createFragment(int pos) {
                return pos == 0 ? new MascotasFragment() : new PerfilFragment();
            }
            @Override public int getItemCount() { return 2; }
        });
        TabLayout tabs = findViewById(R.id.tabs);
        new TabLayoutMediator(tabs, vp, (tab, pos) ->
            tab.setIcon(pos == 0 ? R.drawable.ic_home : R.drawable.ic_dog)).attach();
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_favoritas) {
            startActivity(new Intent(this, FavoritasActivity.class)); return true;
        } else if (id == R.id.mContacto) {
            startActivity(new Intent(this, ContactoActivity.class)); return true;
        } else if (id == R.id.mAcercaDe) {
            startActivity(new Intent(this, AcercaDeActivity.class)); return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
