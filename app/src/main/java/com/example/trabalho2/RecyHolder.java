package com.example.trabalho2;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.BreakIterator;

public class RecyHolder extends RecyclerView.ViewHolder {
    protected TextView t_titulo, t_estado, t_local, t_data, t_descricao;
    public RecyHolder(@NonNull View itemView) {
        super(itemView);
        t_titulo = itemView.findViewById(R.id.t_titulo);
        t_estado = itemView.findViewById(R.id.t_estado);
        t_local = itemView.findViewById(R.id.t_local);
        t_data = itemView.findViewById(R.id.t_data);
        t_descricao = itemView.findViewById(R.id.t_descricao);
    }
}
