package com.example.belajarandroid10pplg2;

public class SiswaModel {
    String Nama;
    String Absen;
    String Alamat;
    int imgSiswa;
    String DetailInfo;

    public SiswaModel( String nama,String absen, String alamat, int imgSiswa, String detailInfo) {
       this.Nama = nama;
       this.Absen = absen;
       this.Alamat = alamat;
       this.imgSiswa = imgSiswa;
       this.DetailInfo = detailInfo;
    }


    public String getNama() {
        return Nama;
    }

    public String getAbsen() {
        return Absen;
    }

    public String getAlamat() {
        return Alamat;
    }

    public int getImageUser() {return  imgSiswa;}

    public String getDetailInfo() {return DetailInfo;}


}
