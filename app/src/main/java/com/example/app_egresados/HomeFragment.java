package com.example.app_egresados;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        // Constructor vacío requerido
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Referencias a los botones

        Button btnDocumentos = view.findViewById(R.id.btnDocumentos); // Nuevo botón



        // Acción: abrir la pantalla de Documentos
        btnDocumentos.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), DocumentosActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
