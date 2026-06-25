package com.example.trabalho2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adaptador extends RecyclerView.Adapter<RecyHolder>  {
    private ArrayList<Demanda> lista;
    private Context context;
    private OnItemClick listener;
    @NonNull
    @Override
    public RecyHolder
    onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(
                R.layout.layout_recycler, parent, false);
        return new RecyHolder(view);
    }
    public Adaptador(ArrayList<Demanda> lista, OnItemClick listener){

        this.lista = lista;
        this.listener = listener;
    }
    public interface OnItemClick {
        void onClick(Demanda d);
    }
    @Override
    public void onBindViewHolder(@NonNull RecyHolder holder, int position) {
            Demanda d = new Demanda();
            holder.t_titulo.setText(lista.get(position).getTitulo());
            holder.t_data.setText(lista.get(position).getData());
            holder.t_local.setText(lista.get(position).getLocal());
            holder.t_descricao.setText(lista.get(position).getDescricao());
            holder.t_estado.setText(lista.get(position).getEstado());
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onClick(d);
                }
            });
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}
