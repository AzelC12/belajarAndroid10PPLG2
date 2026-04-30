package com.example.belajarandroid10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterGame extends RecyclerView.Adapter<AdapterGame.ViewHolder> {

    private List<GameModel> listGame;
    private OnItemClickListener listener;

    // interface klik
    public interface OnItemClickListener {
        void onItemClick(GameModel gameModel);
    }

    // constructor
    public AdapterGame(List<GameModel> listGame, OnItemClickListener listener) {
        this.listGame = listGame;
        this.listener = listener;
    }

    // ViewHolder (hanya untuk pegang view)
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView namaGame, Pembuat, tipeGame;
        ImageView imgGame;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            namaGame = itemView.findViewById(R.id.tvNamaGame);
            Pembuat = itemView.findViewById(R.id.tvPembuat);
            tipeGame = itemView.findViewById(R.id.tvTipe);
            imgGame = itemView.findViewById(R.id.imgSiswa1);
        }
    }

    @NonNull
    @Override
    public AdapterGame.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_game_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterGame.ViewHolder holder, int position) {
        GameModel game = listGame.get(position);

        holder.namaGame.setText(game.getNamaGame());
        holder.Pembuat.setText(game.getPembuat());
        holder.tipeGame.setText(game.getTipeGame());
        holder.imgGame.setImageResource(game.getImgGame());

        // klik item
        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(game);
        });
    }

    @Override
    public int getItemCount() {
        return listGame.size();
    }
}