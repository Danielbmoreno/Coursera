package com.contacto.formulario;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmarActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_confirmar);
        Bundle ex = getIntent().getExtras();
        ((TextView) findViewById(R.id.tvNombre)).setText("Nombre: " + ex.getString("nombre"));
        ((TextView) findViewById(R.id.tvFecha)).setText("Fecha de nacimiento: " + ex.getString("fecha"));
        ((TextView) findViewById(R.id.tvTelefono)).setText("Teléfono: " + ex.getString("telefono"));
        ((TextView) findViewById(R.id.tvEmail)).setText("Email: " + ex.getString("email"));
        ((TextView) findViewById(R.id.tvDescripcion)).setText("Descripción: " + ex.getString("descripcion"));

        findViewById(R.id.btnEditar).setOnClickListener(v -> {
            Intent i = new Intent(this, MainActivity.class);
            i.putExtras(ex);   // los datos regresan precargados
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });
    }
}
