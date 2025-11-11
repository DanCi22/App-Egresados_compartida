/*package com.example.app_egresados;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etNombre;
    private Button btnEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etNombre = findViewById(R.id.et_nombre);
        btnEntrar = findViewById(R.id.btn_entrar);

        btnEntrar.setOnClickListener(v -> {
            String nombreIngresado = etNombre.getText().toString().trim();

            if (!nombreIngresado.isEmpty()) {
                // Guardar en SharedPreferences
                SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
                prefs.edit().putString("nombreUsuario", nombreIngresado).apply();

                // Ir a MainActivity
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show();
            }
        });
    }
}*/

package com.example.app_egresados;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etNombre;
    private Button btnEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etNombre = findViewById(R.id.et_nombre);
        btnEntrar = findViewById(R.id.btn_entrar);

        btnEntrar.setOnClickListener(v -> {
            String nombreIngresado = etNombre.getText().toString().trim();

            if (!nombreIngresado.isEmpty()) {
                // Guardar en SharedPreferences
                SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
                prefs.edit().putString("nombreUsuario", nombreIngresado).apply();

                // Ir a MainActivity
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

