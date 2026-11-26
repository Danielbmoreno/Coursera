package com.mascotas.app;

import java.util.ArrayList;
import java.util.List;

public class DataSet {
    private static final int[] FOTOS = {R.drawable.perro1, R.drawable.perro2, R.drawable.perro3,
        R.drawable.perro4, R.drawable.perro5, R.drawable.perro6, R.drawable.perro7,
        R.drawable.perro8, R.drawable.perro9};

    public static List<Mascota> todas() {
        List<Mascota> l = new ArrayList<>();
        l.add(new Mascota(1, "Firulais", FOTOS[i], 3));
        l.add(new Mascota(2, "Luna", R.drawable.perro2, 5));
        l.add(new Mascota(3, "Max", R.drawable.perro3, 2));
        l.add(new Mascota(4, "Rocky", R.drawable.perro4, 4));
        l.add(new Mascota(5, "Bella", R.drawable.perro5, 1));
        l.add(new Mascota(6, "Toby", R.drawable.perro6, 6));
        return l;
    }

    /** 5 mascotas hardcodeadas para la pantalla de favoritas (Actividad 3). */
    public static List<Mascota> cincoDummy() {
        return new ArrayList<>(todas().subList(0, 5));
    }

    /** Fotos dummy para el perfil (Actividad 4). */
    public static List<Mascota> fotosPerfil() {
        List<Mascota> l = new ArrayList<>();
        int[] ratings = {4, 2, 5, 1, 3, 6, 2, 4, 3};
        for (int i = 0; i < 9; i++)
            l.add(new Mascota(100 + i, "Foto " + (i + 1), FOTOS[i], ratings[i]));
        return l;
    }
}
