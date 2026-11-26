package com.mascotas.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MascotaAdaptador extends RecyclerView.Adapter<MascotaAdaptador.MascotaViewHolder> {

    public interface OnLikeListener { void onLike(Mascota mascota); }

    private final List<Mascota> mascotas;
    private final OnLikeListener listener;   // null en la pantalla de favoritas

    public MascotaAdaptador(List<Mascota> mascotas, OnLikeListener listener) {
        this.mascotas = mascotas;
        this.listener = listener;
    }

    @NonNull @Override
    public MascotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mascota, parent, false);
        return new MascotaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaViewHolder h, int position) {
        Mascota m = mascotas.get(position);
        h.img.setImageResource(m.getFoto());
        h.nombre.setText(m.getNombre());
        h.rating.setText(String.valueOf(m.getRating()));
        if (listener == null) {
            h.like.setVisibility(View.GONE);
            return;
        }
        h.like.setOnClickListener(v -> {
            m.setRating(m.getRating() + 1);
            h.rating.setText(String.valueOf(m.getRating()));
            listener.onLike(m);
        });
    }

    @Override public int getItemCount() { return mascotas.size(); }

    static class MascotaViewHolder extends RecyclerView.ViewHolder {
        final ImageView img;
        final TextView nombre, rating;
        final ImageButton like;
        MascotaViewHolder(@NonNull View v) {
            super(v);
            img = v.findViewById(R.id.imgFoto);
            nombre = v.findViewById(R.id.tvNombre);
            rating = v.findViewById(R.id.tvRating);
            like = v.findViewById(R.id.btnLike);
        }
    }
}
