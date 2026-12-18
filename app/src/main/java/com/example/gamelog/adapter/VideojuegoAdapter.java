
package com.example.gamelog.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gamelog.R;
import com.example.gamelog.data.Videojuego;

import java.util.ArrayList;
import java.util.List;

public class VideojuegoAdapter extends RecyclerView.Adapter<VideojuegoAdapter.VideojuegoViewHolder> {

    private List<Videojuego> listaVideojuegos;
    private final OnVideojuegoClickListener listener;
    private final OnVideojuegoLongClickListener longClickListener;

    public interface OnVideojuegoClickListener {
        void onClick(Videojuego videojuego);
    }

    public interface OnVideojuegoLongClickListener {
        void onLongClick(Videojuego videojuego);
    }

    public VideojuegoAdapter(
            OnVideojuegoClickListener listener,
            OnVideojuegoLongClickListener longClickListener) {

        this.listaVideojuegos = new ArrayList<>();
        this.listener = listener;
        this.longClickListener = longClickListener;
    }

    public void actualizarLista(List<Videojuego> nuevaLista) {
        listaVideojuegos = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VideojuegoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_videojuego, parent, false);

        return new VideojuegoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull VideojuegoViewHolder holder, int position) {

        Videojuego videojuego = listaVideojuegos.get(position);

        holder.titulo.setText(videojuego.getTitulo());
        holder.plataforma.setText(videojuego.getPlataforma());
        holder.genero.setText(videojuego.getGenero());
        holder.estado.setText(videojuego.getEstado());
        holder.valoracion.setText(
                "⭐ " + videojuego.getValoracion() + "/10"
        );

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onClick(videojuego);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onLongClick(videojuego);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return listaVideojuegos.size();
    }

    static class VideojuegoViewHolder extends RecyclerView.ViewHolder {

        TextView titulo;
        TextView plataforma;
        TextView genero;
        TextView estado;
        TextView valoracion;

        public VideojuegoViewHolder(@NonNull View itemView) {
            super(itemView);

            titulo = itemView.findViewById(R.id.txtTitulo);
            plataforma = itemView.findViewById(R.id.txtPlataforma);
            genero = itemView.findViewById(R.id.txtGenero);
            estado = itemView.findViewById(R.id.txtEstado);
            valoracion = itemView.findViewById(R.id.txtValoracion);
        }
    }
}
