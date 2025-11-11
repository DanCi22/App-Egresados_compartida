package com.example.app_egresados;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MensajeAdapter extends RecyclerView.Adapter<MensajeAdapter.ViewHolder> {
    private List<Mensaje> listaMensajes;
    private String nombreUsuario; // ✅ agregamos el nombre del usuario actual

    public MensajeAdapter(List<Mensaje> listaMensajes, String nombreUsuario) {
        this.listaMensajes = listaMensajes;
        this.nombreUsuario = nombreUsuario;
    }

    @Override
    public int getItemViewType(int position) {
        if (listaMensajes.get(position).getNombre().equals(nombreUsuario)) {
            return 1; // mensaje enviado
        } else {
            return 0; // mensaje recibido
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == 1) {
            view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_mensage_enviado, parent, false);
        } else {
            view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_mensage_recibido, parent, false);
        }
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Mensaje mensaje = listaMensajes.get(position);
        holder.nombre.setText(mensaje.getNombre());
        holder.texto.setText(mensaje.getTexto());
    }

    @Override
    public int getItemCount() {
        return listaMensajes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, texto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.nombreMensaje);
            texto = itemView.findViewById(R.id.textoMensaje);
        }
    }
}
