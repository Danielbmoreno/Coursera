package com.mascotas.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FotoAdaptador extends RecyclerView.Adapter<FotoAdaptador.FotoViewHolder> {
    private final List<Mascota> fotos;
    public FotoAdaptador(List<Mascota> fotos) { this.fotos = fotos; }

    @NonNull @Override
    public FotoViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
        return new FotoViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_foto, p, false));
    }
    @Override public void onBindViewHolder(@NonNull FotoViewHolder h, int i) {
        h.img.setImageResource(fotos.get(i).getFoto());
        h.rating.setText(String.valueOf(fotos.get(i).getRating()));
    }
    @Override public int getItemCount() { return fotos.size(); }

    static class FotoViewHolder extends RecyclerView.ViewHolder {
        final ImageView img; final TextView rating;
        FotoViewHolder(@NonNull View v) {
            super(v);
            img = v.findViewById(R.id.imgFoto);
            rating = v.findViewById(R.id.tvRating);
        }
    }
}
