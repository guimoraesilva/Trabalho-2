package com.example.trabalho2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class BD extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION=1;
    private static final String DATABASE_NAME = "banco";

    public BD(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(
                "CREATE TABLE IF NOT EXISTS demanda ("+
                        "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "titulo TEXT,"+
                        "descricao TEXT,"+
                        "local TEXT,"+
                        "data TEXT,"+
                        "estado TEXT,"+
                        "imagem TEXT"+
                        ")"
        );
        Log.i("##", "Tabela Demanda Criada");
    }

    public void salvarDados(Demanda d){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("titulo", d.getTitulo());
        valores.put("descricao", d.getDescricao());
        valores.put("local", d.getLocal());
        valores.put("data", d.getData());
        valores.put("estado", d.getEstado());
        valores.put("imagem", d.getImagem());
        db.insert("demanda", null, valores);
        db.close();
        Log.i("##", "Dados Salvos");
    }
    public ArrayList<Demanda> getLista(){
        ArrayList<Demanda> lista = new ArrayList<Demanda>();

        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                "demanda",null,null,null,
                null,null,null);
        if(cursor.moveToFirst()){
            do{
                String titulo = cursor.getString(cursor.getColumnIndexOrThrow("titulo"));
                String descricao = cursor.getString(cursor.getColumnIndexOrThrow("descricao"));
                String local = cursor.getString(cursor.getColumnIndexOrThrow("local"));
                String data = cursor.getString(cursor.getColumnIndexOrThrow("data"));
                String estado = cursor.getString(cursor.getColumnIndexOrThrow("estado"));
                String imagem = cursor.getString(cursor.getColumnIndexOrThrow("imagem"));
                Demanda d = new Demanda(titulo, descricao, local, data, estado, imagem);
                lista.add(d);
            }while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        for(int i = 0; i<lista.size();i++){
            Log.i("##", lista.get(i).getTitulo());
            Log.i("##", lista.get(i).getDescricao());
            Log.i("##", lista.get(i).getLocal());
            Log.i("##", lista.get(i).getData());
            Log.i("##", lista.get(i).getEstado());
            Log.i("##", "----------");
        }

        return lista;
    }
    public boolean atualizaEstado(String id, String novoEstado){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("estado", novoEstado);
        db.update("demanda", valores, "_id=?", new String[]{id});
        db.close();
        Log.i("##", "Estado Atualizado");
        return true;
    }
    public void deletar(String id){
        SQLiteDatabase db = getWritableDatabase();
        db.delete("demanda", "_id=?", new String[]{id});
        db.close();
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
}