package com.mascotas.app;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class ContactoActivity extends AppCompatActivity {
    // IMPORTANTE: usa una cuenta Gmail con verificación en 2 pasos y una "contraseña de aplicación".
    // No subas tu contraseña real a GitHub.
    private static final String CUENTA = "tucorreo@gmail.com";
    private static final String CLAVE = "CONTRASEÑA_DE_APLICACION";

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_contacto);
        setTitle("Contacto");
        EditText nombre = findViewById(R.id.etNombre);
        EditText correo = findViewById(R.id.etCorreo);
        EditText mensaje = findViewById(R.id.etMensaje);

        findViewById(R.id.btnEnviar).setOnClickListener(v -> {
            String cuerpo = "De: " + nombre.getText() + " <" + correo.getText() + ">\n\n" + mensaje.getText();
            new Thread(() -> {
                boolean ok = enviar(cuerpo);
                runOnUiThread(() -> Toast.makeText(this,
                    ok ? "Comentario enviado" : "Error al enviar", Toast.LENGTH_LONG).show());
            }).start();
        });
    }

    private boolean enviar(String cuerpo) {
        Properties p = new Properties();
        p.put("mail.smtp.host", "smtp.gmail.com");
        p.put("mail.smtp.port", "587");
        p.put("mail.smtp.auth", "true");
        p.put("mail.smtp.starttls.enable", "true");
        Session s = Session.getInstance(p, new Authenticator() {
            @Override protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(CUENTA, CLAVE);
            }
        });
        try {
            Message m = new MimeMessage(s);
            m.setFrom(new InternetAddress(CUENTA));
            m.setRecipients(Message.RecipientType.TO, InternetAddress.parse(CUENTA));
            m.setSubject("Comentario desde la app Mascotas");
            m.setText(cuerpo);
            Transport.send(m);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
