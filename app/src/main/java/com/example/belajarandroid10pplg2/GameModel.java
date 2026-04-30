package com.example.belajarandroid10pplg2;

public class GameModel {
    String NamaGame;
    String Pembuat;
    String TipeGame;
    int ImgGame;
    String DetailGame;

    public GameModel( String namaGame,String pembuat,String tipeGame, int imgGame, String detailGame1) {
        this.NamaGame = namaGame;
        this.Pembuat = pembuat;
        this.TipeGame = tipeGame;
        this.ImgGame = imgGame;
        this.DetailGame = detailGame1;
    }

    public String getNamaGame() {
        return NamaGame;
    }

    public String getPembuat() {
        return Pembuat;
    }

    public String getTipeGame() {
        return TipeGame;
    }

    public int getImgGame() {
        return ImgGame;
    }
    public String getDetailGame(){
        return DetailGame;
    }
}
