package com.example.trabalho2;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity{
    private Toolbar toolbar;
    private SQLiteDatabase banco;
    private DrawerLayout drawer;
    private NavigationView navigation;
    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);
        drawer = findViewById(R.id.mainn);
        navigation = findViewById(R.id.nav0);
        layout = findViewById(R.id.leiaute);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leiaute), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toogle = new ActionBarDrawerToggle(
                MainActivity.this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toogle);
        toogle.syncState();
        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.id_item0) {
                    startActivity(new Intent(MainActivity.this, MainActivity.class));
                }
                if (menuItem.getItemId() == R.id.id_item1) {
                    startActivity(new Intent(MainActivity.this, CadastroDemanda.class));
                }
                if (menuItem.getItemId() == R.id.id_item2) {
                    startActivity(new Intent(MainActivity.this, TelaListagemChamados.class));
                }
                if (menuItem.getItemId() == R.id.id_item3) {
                    startActivity(new Intent(MainActivity.this, TelaEstatistica.class));
                }
                if (menuItem.getItemId() == R.id.id_item4) {
                    ;
                    startActivity(new Intent(MainActivity.this, Sobre.class));
                }
                return false;
            }
        });
    }
}