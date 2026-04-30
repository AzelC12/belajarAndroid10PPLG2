package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListGame extends AppCompatActivity {

    RecyclerView rvListGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_game);

        rvListGame =  (RecyclerView) findViewById(R.id.rvListGame);
        ArrayList<GameModel> listGame = new ArrayList<>();

        GameModel Game1 = new GameModel("Mobile Legend","Moonton","MOBA",R.drawable.download,"Mobile Legends: Bang Bang (MLBB) adalah game mobile Multiplayer Online Battle Arena (MOBA) 5v5 yang dikembangkan oleh Moonton dan dirilis pada 2016. Game ini sangat populer di Asia Tenggara, di mana dua tim bertarung di tiga jalur (lane) untuk menghancurkan base lawan. Pemain memilih satu dari berbagai karakter (\"Hero\") dengan peran khusus: Tank, Marksman, Assassin, Fighter, Mage, atau Support.");
        GameModel Game2 = new GameModel("Pubg", "Tencent","FPS", R.drawable.pubg,"PUBG (PlayerUnknown's Battlegrounds) adalah permainan battle royale populer di mana 100 pemain terjun ke pulau terpencil, mencari senjata/perlengkapan, dan bertarung menjadi yang terakhir bertahan dalam zona yang terus menyusut. Tersedia di PC dan mobile, game ini menekankan strategi, taktik, dan kerjasama tim (solo, duo, atau skuad)");
        GameModel Game3 = new GameModel("Honor Of King", "Tencent", "MOBA", R.drawable.hok, "Honor of Kings (HoK) adalah game Multiplayer Online Battle Arena (MOBA) seluler 5v5 terpopuler di dunia yang dikembangkan oleh TiMi Studio Group dan diterbitkan oleh Tencent Games. Game ini menawarkan pertempuran strategis cepat dengan lebih dari 100 hero unik, berfokus pada kerja sama tim untuk menghancurkan markas lawan");
        GameModel Game4 = new GameModel("Free Fire","Garena","Battle Royal",R.drawable.fre,"Free Fire adalah game battle royale yang mempertemukan 50 pemain dalam satu map untuk bertahan hidup hingga akhir. Setiap pemain harus mencari senjata, perlengkapan, dan strategi terbaik untuk mengalahkan lawan. Game ini terkenal ringan dan bisa dimainkan di berbagai jenis HP, sehingga sangat populer di kalangan pemain mobile.");
        GameModel Game5 = new GameModel("Genshin Impact","Mihoyo","RPG/Open world",R.drawable.ge,"Genshin Impact adalah game RPG dunia terbuka yang memungkinkan pemain menjelajahi dunia luas dengan visual anime yang indah. Pemain dapat mengumpulkan berbagai karakter dengan kemampuan elemen berbeda, menyelesaikan quest, melawan monster, dan menikmati cerita yang mendalam serta penuh petualangan.");
        GameModel Game6 = new GameModel("Call Of Duty","Activision","FPS",R.drawable.ca,"Call of Duty Mobile menghadirkan pengalaman tembak-menembak dengan grafis tinggi dan gameplay cepat. Terdapat berbagai mode seperti multiplayer klasik dan battle royale. Pemain bisa memilih berbagai senjata, karakter, dan skill untuk bertarung secara kompetitif melawan pemain lain di seluruh dunia.");
        GameModel Game7 = new GameModel("Clash of Clans","Supercell","Strategy",R.drawable.coc,"Clash of Clans adalah game strategi di mana pemain membangun desa, melatih pasukan, dan menyerang desa pemain lain. Selain itu, pemain juga bisa bergabung dalam clan untuk bekerja sama dalam perang clan. Game ini mengutamakan strategi, manajemen sumber daya, dan kerja sama tim.");
        GameModel Game8 = new GameModel("Minecraft","Mojang","Sandbox",R.drawable.min,"Minecraft adalah game sandbox yang memberikan kebebasan penuh kepada pemain untuk membangun, menjelajah, dan bertahan hidup di dunia berbentuk blok. Pemain bisa membuat bangunan, bertani, melawan monster, atau sekadar berkreasi tanpa batas sesuai imajinasi mereka.");
        GameModel Game9 = new GameModel("Roblox","Roblox Corporation","Sandbox",R.drawable.ro,"Roblox adalah platform game yang memungkinkan pemain memainkan dan membuat berbagai game sendiri. Terdapat ribuan game dengan berbagai genre yang dibuat oleh komunitas. Game ini sangat populer karena memberikan kebebasan kreativitas tanpa batas.");
        GameModel Game10 = new GameModel("Asphalt 9","Gameloft","Racing",R.drawable.as,"Asphalt 9 adalah game balap mobil dengan grafis tinggi dan efek visual yang memukau. Pemain dapat mengendarai berbagai mobil super dan mengikuti berbagai mode balapan. Gameplay cepat dan penuh aksi membuat game ini sangat seru untuk dimainkan.");

        listGame.add(Game1);
        listGame.add(Game2);
        listGame.add(Game3);
        listGame.add(Game4);
        listGame.add(Game5);
        listGame.add(Game6);
        listGame.add(Game7);
        listGame.add(Game8);
        listGame.add(Game9);
        listGame.add(Game10);

        AdapterGame adapter = new AdapterGame(listGame, gameModel ->{
            Toast.makeText(this, "Game " + gameModel.getNamaGame(), Toast.LENGTH_SHORT).show();
            Intent in = new Intent(ListGame.this,DetailGame.class);
            in.putExtra("namaGame",gameModel.getNamaGame());
            in.putExtra("detailGame1", gameModel.getDetailGame());
            in.putExtra("imgGame", gameModel.getImgGame());
            startActivity(in);

        } );

        rvListGame.setLayoutManager(new LinearLayoutManager(this));
        rvListGame.setAdapter(adapter);

    }
}