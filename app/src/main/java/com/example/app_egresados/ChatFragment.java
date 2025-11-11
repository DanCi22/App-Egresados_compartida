package com.example.app_egresados;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {

    private RecyclerView rvMensajes;
    private EditText txtMensaje;
    private Button btnEnviar;
    private DatabaseReference chatRef;
    private MensajeAdapter adapter;
    private List<Mensaje> listaMensajes = new ArrayList<>();
    private String nombreUsuario;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        rvMensajes = view.findViewById(R.id.rvMensajes);
        txtMensaje = view.findViewById(R.id.txtMensaje);
        btnEnviar = view.findViewById(R.id.btnEnviar);

        TextView nombreUsuarioChat = view.findViewById(R.id.nombreUsuarioChat);

        // ✅ Obtener nombre guardado
        SharedPreferences prefs = requireActivity().getSharedPreferences("usuario", android.content.Context.MODE_PRIVATE);
        nombreUsuario = prefs.getString("nombreUsuario", "Invitado");


        // ✅ Configurar lista
        LinearLayoutManager lm = new LinearLayoutManager(getContext());
        lm.setStackFromEnd(true);
        rvMensajes.setLayoutManager(lm);
        adapter = new MensajeAdapter(listaMensajes, nombreUsuario);
        rvMensajes.setAdapter(adapter);

        // ✅ Conexión a Firebase
        chatRef = FirebaseDatabase.getInstance("https://app-egresados-a5f73-default-rtdb.firebaseio.com/")
                .getReference("chat");

        // ✅ Escuchar cambios
        chatRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                listaMensajes.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Mensaje msg = ds.getValue(Mensaje.class);
                    if (msg != null) listaMensajes.add(msg);
                }
                adapter.notifyDataSetChanged();
                rvMensajes.scrollToPosition(listaMensajes.size() - 1);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });

        // ✅ Enviar mensaje
        btnEnviar.setOnClickListener(v -> {
            String texto = txtMensaje.getText().toString().trim();
            if (!texto.isEmpty()) {
                Mensaje nuevo = new Mensaje(nombreUsuario, texto);
                chatRef.push().setValue(nuevo);
                txtMensaje.setText("");
            }
        });

        return view;
    }
}
