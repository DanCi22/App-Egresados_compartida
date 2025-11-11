package com.example.app_egresados;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {

    private TextView tvName, tvEmail, tvStudentId, tvCareer, tvStatus, tvAdmissionDate;
    private DatabaseReference usuariosRef;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Referencias UI
        tvName = view.findViewById(R.id.tv_name);
        tvEmail = view.findViewById(R.id.tv_email);
        tvStudentId = view.findViewById(R.id.tv_student_id);
        tvCareer = view.findViewById(R.id.tv_career);
        tvStatus = view.findViewById(R.id.tv_status);
        tvAdmissionDate = view.findViewById(R.id.tv_admission_date);

        // Obtener usuario logueado
        SharedPreferences prefs = requireActivity().getSharedPreferences("usuario", Context.MODE_PRIVATE);
        String nombreUsuario = prefs.getString("nombreUsuario", null);

        if (nombreUsuario == null) {
            Toast.makeText(getContext(), "No se encontró usuario logueado", Toast.LENGTH_SHORT).show();
            return view;
        }

        // Referencia a Firebase
        usuariosRef = FirebaseDatabase.getInstance().getReference("usuarios").child(nombreUsuario);

        // Leer datos del usuario
        usuariosRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String nombre = snapshot.child("nombre").getValue(String.class);
                    String email = snapshot.child("email").getValue(String.class);
                    String matricula = snapshot.child("matricula").getValue(String.class);
                    String carrera = snapshot.child("carrera").getValue(String.class);
                    String estatus = snapshot.child("estatus").getValue(String.class);
                    String fechaIngreso = snapshot.child("fechaIngreso").getValue(String.class);

                    tvName.setText(nombre);
                    tvEmail.setText(email);
                    tvStudentId.setText("ID: " + matricula);
                    tvCareer.setText(carrera);
                    tvStatus.setText(estatus);
                    tvAdmissionDate.setText(fechaIngreso);
                } else {
                    Toast.makeText(getContext(), "No se encontraron datos del usuario", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Error al conectar con Firebase", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
