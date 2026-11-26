package com.mascotas.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class PerfilFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inflater.inflate(R.layout.fragment_perfil, c, false);
        RecyclerView rv = v.findViewById(R.id.rvFotos);
        rv.setLayoutManager(new GridLayoutManager(getContext(), 3));   // Grid de 3 columnas
        rv.setAdapter(new FotoAdaptador(DataSet.fotosPerfil()));
        return v;
    }
}
