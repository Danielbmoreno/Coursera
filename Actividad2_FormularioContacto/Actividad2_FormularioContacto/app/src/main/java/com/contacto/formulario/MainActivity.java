package com.contacto.formulario;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private TextInputEditText etNombre, etFecha, etTelefono, etEmail, etDescripcion;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        etNombre = findViewById(R.id.etNombre);
        etFecha = findViewById(R.id.etFecha);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmail);
        etDescripcion = findViewById(R.id.etDescripcion);

        // Datos precargados cuando se llega desde "Editar datos"
        Bundle ex = getIntent().getExtras();
        if (ex != null) {
            etNombre.setText(ex.getString("nombre"));
            etFecha.setText(ex.getString("fecha"));
            etTelefono.setText(ex.getString("telefono"));
            etEmail.setText(ex.getString("email"));
            etDescripcion.setText(ex.getString("descripcion"));
        }

        etFecha.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this,
                (view, y, m, d) -> etFecha.setText(d + "/" + (m + 1) + "/" + y),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnSiguiente).setOnClickListener(v -> {
            Intent i = new Intent(this, ConfirmarActivity.class);
            i.putExtra("nombre", String.valueOf(etNombre.getText()));
            i.putExtra("fecha", String.valueOf(etFecha.getText()));
            i.putExtra("telefono", String.valueOf(etTelefono.getText()));
            i.putExtra("email", String.valueOf(etEmail.getText()));
            i.putExtra("descripcion", String.valueOf(etDescripcion.getText()));
            startActivity(i);
        });
    }
}
