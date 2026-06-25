package com.example.trabalho2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

public class TelaListagemChamados extends AppCompatActivity {

    private Toolbar toolbar;
    private DrawerLayout drawer;
    private NavigationView navigation;
    private LinearLayout layout;

    private BD bd;
    private RecyclerView recycler;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_listagem_chamados);
        drawer = findViewById(R.id.mainL);
        navigation = findViewById(R.id.nav3);
        layout = findViewById(R.id.leiauteListagem);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leiauteListagem), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recycler = findViewById(R.id.recycler);
        bd = new BD(this, "banco", null, 1);

        Adaptador adaptador = new Adaptador(bd.getLista(), new Adaptador.OnItemClick() {
            @Override
            public void onClick(Demanda d) {
                startActivity(new Intent(TelaListagemChamados.this, MainActivity.class));
            }
        });


        RecyclerView.LayoutManager manager = new GridLayoutManager(this,2);
        recycler.setLayoutManager(manager);
        recycler.setHasFixedSize(true);
        recycler.setAdapter(adaptador);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toogle = new ActionBarDrawerToggle(
                TelaListagemChamados.this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toogle);
        toogle.syncState();
        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.id_item0) {
                    startActivity(new Intent(TelaListagemChamados.this, MainActivity.class));
                }
                if (menuItem.getItemId() == R.id.id_item1) {
                    startActivity(new Intent(TelaListagemChamados.this, CadastroDemanda.class));
                }
                if (menuItem.getItemId() == R.id.id_item2) {
                    startActivity(new Intent(TelaListagemChamados.this, TelaListagemChamados.class));
                }
                if (menuItem.getItemId() == R.id.id_item3) {
                    startActivity(new Intent(TelaListagemChamados.this, TelaEstatistica.class));
                }
                if (menuItem.getItemId() == R.id.id_item4) {
                    ;
                    startActivity(new Intent(TelaListagemChamados.this, Sobre.class));
                }
                return false;
            }
        });
    }
}