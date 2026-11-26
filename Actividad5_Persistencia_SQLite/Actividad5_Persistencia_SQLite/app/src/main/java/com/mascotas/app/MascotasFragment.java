package com.mascotas.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MascotasFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inflater.inflate(R.layout.fragment_mascotas, c, false);
        RecyclerView rv = v.findViewById(R.id.rvMascotas);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        BaseDatos bd = new BaseDatos(requireContext());
        rv.setAdapter(new MascotaAdaptador(DataSet.todas(), m -> bd.guardarRating(m)));
        return v;
    }
}
