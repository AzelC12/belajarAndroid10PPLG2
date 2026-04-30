package com.example.belajarandroid10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterListSiswa extends RecyclerView.Adapter<AdapterListSiswa.ViewHolder> {

    private List<SiswaModel> listSiswa;

    OnItemClickListener listener;
    public interface OnItemClickListener{
        void onItemClick(SiswaModel siswaModel);
    }

    // constructor
    public AdapterListSiswa(List<SiswaModel> listSiswa,OnItemClickListener listener) {
        this.listSiswa = listSiswa;
        this.listener = listener;
    }


    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView Nama, Absen, Alamat;
        ImageView imgSiswa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            Nama = itemView.findViewById(R.id.Nama);
            Absen = itemView.findViewById(R.id.Absen);
            Alamat = itemView.findViewById(R.id.Alamat);
            imgSiswa = itemView.findViewById(R.id.imgSiswa);
        }
    }

    @NonNull
    @Override
    public AdapterListSiswa.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_siswa_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterListSiswa.ViewHolder holder, int position) {
        SiswaModel siswa = listSiswa.get(position);

        holder.Nama.setText(siswa.getNama());
        holder.Absen.setText(siswa.getAbsen());
        holder.Alamat.setText(siswa.getAlamat());
        holder.imgSiswa.setImageResource(siswa.getImageUser());

        holder.itemView.setOnClickListener(view -> {
            listener.onItemClick(siswa);
        });

    }




    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}