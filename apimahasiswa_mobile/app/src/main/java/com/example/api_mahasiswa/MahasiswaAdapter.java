package com.example.api_mahasiswa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.api_mahasiswa.model.Mahasiswa;

import java.util.List;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaAdapter.ViewHolder> {

    private List<Mahasiswa> mahasiswaList;
    private OnActionClickListener listener;

    public interface OnActionClickListener {
        void onEdit(Mahasiswa mahasiswa);
        void onDelete(String id);
    }

    public MahasiswaAdapter(List<Mahasiswa> mahasiswaList, OnActionClickListener listener) {
        this.mahasiswaList = mahasiswaList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mahasiswa, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Mahasiswa m = mahasiswaList.get(position);
        holder.tvNama.setText(m.getNama());
        holder.tvNim.setText(m.getNim());
        holder.tvDetail.setText(m.getJk() + ", " + m.getUsia() + " thn");

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(m));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(m.getId()));
    }

    @Override
    public int getItemCount() {
        return mahasiswaList.size();
    }

    public void setData(List<Mahasiswa> newList) {
        this.mahasiswaList = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvNim, tvDetail;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvNim = itemView.findViewById(R.id.tvNim);
            tvDetail = itemView.findViewById(R.id.tvDetail);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}