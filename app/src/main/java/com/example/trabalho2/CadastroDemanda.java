package com.example.trabalho2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.textfield.TextInputEditText;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CadastroDemanda extends AppCompatActivity implements View.OnClickListener{
    private BD bd;
    private Button btnSalvar, btnCamera;
    private ImageView mostraFoto;
    private TextInputEditText txtTituloDemanda, txtDescricao, txtLocal;
    private TextView txtRetorno;
    private static final int CAMERA_REQUEST = 123;
    private String fotoEmBase64 = null;
    private Toolbar toolbar;
    private ArrayList<Demanda> listad;
    private DrawerLayout drawer;
    private NavigationView navigation;
    private LinearLayout layout;
    private int indiceLista, foto;
    private Spinner spinner;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        foto = 0;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_demanda);
        drawer = findViewById(R.id.maind);
        navigation = findViewById(R.id.nav1);
        layout = findViewById(R.id.leiauteD);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leiauteD), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnSalvar = findViewById(R.id.btnSalvar);
        btnSalvar.setOnClickListener(this);
        btnCamera = findViewById(R.id.btnCamera);
        mostraFoto = findViewById(R.id.mostraFoto);
        spinner = findViewById(R.id.spinnerEstado);
        List<String> categories = new ArrayList<>();
        categories.add("Estado do chamado");
        categories.add("Aberto");
        categories.add("Em andamento");
        categories.add("Concluído");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        txtTituloDemanda = findViewById(R.id.txtTituloDemanda);
        txtDescricao = findViewById(R.id.txtDescricao);
        txtLocal = findViewById(R.id.txtLocal);
        bd = new BD(this, "banco", null, 1);
        listad = new ArrayList<Demanda>();
        indiceLista = 0;

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toogle = new ActionBarDrawerToggle(
                CadastroDemanda.this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toogle);
        toogle.syncState();
        navigation.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.id_item0) {
                    startActivity(new Intent(CadastroDemanda.this, MainActivity.class));
                }
                if (menuItem.getItemId() == R.id.id_item1) {
                    startActivity(new Intent(CadastroDemanda.this, CadastroDemanda.class));
                }
                if (menuItem.getItemId() == R.id.id_item2) {
                    startActivity(new Intent(CadastroDemanda.this, TelaListagemChamados.class));
                }
                if (menuItem.getItemId() == R.id.id_item3) {
                    startActivity(new Intent(CadastroDemanda.this, TelaEstatistica.class));
                }
                if (menuItem.getItemId() == R.id.id_item4) {
                    ;
                    startActivity(new Intent(CadastroDemanda.this, Sobre.class));
                }
                return false;
            }
        });
        btnCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(i, CAMERA_REQUEST);
            }
        });
    }

    @Override
    public void onClick(View view) {
        if (view == btnSalvar) {if(this.txtTituloDemanda.getText().toString().isEmpty()||this.txtTituloDemanda.getText().toString().isEmpty()||this.txtDescricao.getText().toString().isEmpty()||this.txtLocal.getText().toString().isEmpty()){
            Toast.makeText(this, "Favor, preencher todos os dados.", Toast.LENGTH_SHORT).show();
            }else if(this.spinner.getSelectedItem().toString()=="Estado do chamado"){
                Toast.makeText(this, "Favor, selecionar estado do chamado.", Toast.LENGTH_SHORT).show();
            }else if(this.foto == 0){
            Toast.makeText(this, "Favor, adicionar uma foto ao chamado.", Toast.LENGTH_SHORT).show();
            }else{
                LocalDateTime dataa = LocalDateTime.now();
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String titulo = this.txtTituloDemanda.getText().toString();
                String descricao = this.txtDescricao.getText().toString();
                String local = this.txtLocal.getText().toString();
                String data = dataa.format(fmt);
                String estado = this.spinner.getSelectedItem().toString();
                String imagem = this.fotoEmBase64;

                Demanda d = new Demanda(titulo, descricao, local, data, estado, imagem);
                bd.salvarDados(d);
                this.txtTituloDemanda.setText("");
                this.txtDescricao.setText("");
                this.txtLocal.setText("");
                this.spinner.setSelection(0);
                foto = 0;
                Toast.makeText(this, "Dados Salvos", Toast.LENGTH_SHORT).show();
            }
        }
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == CAMERA_REQUEST && resultCode == RESULT_OK && data !=null){
            Bundle extras = data.getExtras();
            Bitmap fotoCapturada = (Bitmap) extras.get("data");
            mostraFoto.setImageBitmap(fotoCapturada);
            foto = 1;
            ByteArrayOutputStream stream  = new ByteArrayOutputStream();
            fotoCapturada.compress(Bitmap.CompressFormat.JPEG, 70, stream);
            byte[] bytesdaFoto = stream.toByteArray();
            fotoEmBase64 = android.util.Base64.encodeToString(bytesdaFoto, Base64.DEFAULT);
        }
    }
}