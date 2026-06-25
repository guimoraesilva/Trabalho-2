package com.example.trabalho2;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;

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

import java.util.ArrayList;

public class TelaEstatistica extends AppCompatActivity {

    private Toolbar toolbar;
    private DrawerLayout drawer;
    private NavigationView navigation;
    private LinearLayout layout;

    private TextView txtAbertos, txtEmAndamento, txtConcluidos, txtTotal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_estatistica);
        drawer = findViewById(R.id.mainE);
        navigation = findViewById(R.id.nav4);
        layout = findViewById(R.id.leiauteEstatistica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leiauteEstatistica), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtAbertos = findViewById(R.id.txtAbertos);
        txtEmAndamento = findViewById(R.id.txtEmAndamento);
        txtConcluidos = findViewById(R.id.txtConcluidos);
        txtTotal = findViewById(R.id.txtTotal);
        BD bd = new BD(this, "banco", null, 2); // ajuste se sua versão for 1
        ArrayList<Demanda> lista = bd.getLista();

        int abertos = 0;
        int emAndamento = 0;
        int concluidos = 0;

        for (Demanda d : lista) {
            String estado = d.getEstado();
            if ("Aberto".equalsIgnoreCase(estado)) abertos++;
            else if ("Em andamento".equalsIgnoreCase(estado)) emAndamento++;
            else if ("Concluído".equalsIgnoreCase(estado) || "Concluido".equalsIgnoreCase(estado)) concluidos++;
        }

        txtTotal.setText("Total: " + lista.size());
        txtAbertos.setText("Abertos: " + abertos);
        txtEmAndamento.setText("Em andamento: " + emAndamento);
        txtConcluidos.setText("Concluídos: " + concluidos);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toogle = new ActionBarDrawerToggle(
                TelaEstatistica.this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toogle);
        toogle.syncState();
        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.id_item0) {
                    startActivity(new Intent(TelaEstatistica.this, MainActivity.class));
                }
                if (menuItem.getItemId() == R.id.id_item1) {
                    startActivity(new Intent(TelaEstatistica.this, CadastroDemanda.class));
                }
                if (menuItem.getItemId() == R.id.id_item2) {
                    startActivity(new Intent(TelaEstatistica.this, TelaListagemChamados.class));
                }
                if (menuItem.getItemId() == R.id.id_item3) {
                    startActivity(new Intent(TelaEstatistica.this, TelaEstatistica.class));
                }
                if (menuItem.getItemId() == R.id.id_item4) {
                    ;
                    startActivity(new Intent(TelaEstatistica.this, Sobre.class));
                }
                return false;
            }
        });
    }
}