package com.example.projetopdm_ii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class Tela02 extends AppCompatActivity implements MediaPlayer.OnCompletionListener, SeekBar.OnSeekBarChangeListener, Runnable, View.OnClickListener{
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;
    private DrawerLayout drawerLayout;

    private MediaPlayer mediaPlayer; //objeto que reproduzir uma musica
    private SeekBar seekbar;
    private Handler handler;
    private int musica, indiceLista;
    private ArrayList<Playlist> lista;
    private CardView card1,card2,card3,card4,card5;
    private TextView textoMusicaSelecionada, textoMusicaTocando, placarTempoAtual, placarTempoRestante;
    private ImageView imgPreview, imgNext;
    private NavigationView navigationView;
    //___________________________________________________________________________________________________________________________

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this); ///a depender do tipo de dispositivo, o app ira prenecer a tela toda no maximo posivel
        setContentView(R.layout.activity_tela02);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.iddrawer), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        toolbar = findViewById(R.id.toolbar);

        ///atribui a toolbar o "poder" de ActionBar
        setSupportActionBar(toolbar); ///voltar para a tela anterio. Transformar a ActionBar(pode ter o botão de voltar. Menu de tes pontinhos ou colocar icones na barra) em uma toobar

        ///habilita o botão de voltar             | so aparece a seta se tiver essa linha
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); ///🠔 setDisplayHomeAsUpEnabled da poder de barra de musicas
        seekbar = findViewById(R.id.seekBar);  ///findViewById mapeamento
        seekbar.setOnSeekBarChangeListener(this);
        handler = new Handler(); ///fazendo um paralelo
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                if (menuItem.getItemId() == R.id.idhome){
                    drawerLayout.close();
                    startActivity(new Intent(Tela02.this, TelaHome.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idTela02){
                    drawerLayout.close();
                    return true;
                }
                if (menuItem.getItemId() == R.id.idtela03){
                    drawerLayout.close();
                    startActivity(new Intent(Tela02.this, Tela03.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idquiz){
                    drawerLayout.close();
                    startActivity(new Intent(Tela02.this, Quiz.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idsobre){
                    drawerLayout.close();
                    startActivity(new Intent(Tela02.this, Tela03.class));
                    return true;
                }
                return false;
            }
        });

        musica = R.raw.forrodofarol_quincasmoreira;

        lista = new ArrayList<Playlist>(); /// estanciei a lista e
        //add itens na lista
        lista.add(new Playlist("Forro do Farol", R.raw.forrodofarol_quincasmoreira));
        lista.add(new Playlist("Hard Red Heart - Blue Beat Review", R.raw.hardredheart));
        lista.add(new Playlist("Paradise - Anno Domini Beats", R.raw.paradise));
        lista.add(new Playlist("Purple Desire - The Grey Room _ Clark Sims", R.raw.purpledesire));
        lista.add(new Playlist("Six Seven", R.raw.sixseven));
        lista.add(new Playlist("Mukbang - The Soundlings", R.raw.mukbang));

        card1 = findViewById(R.id.card1);
        card1.setOnClickListener(this); ///metodo de toque
        card2 = findViewById(R.id.card2); ///mapeamento
        card2.setOnClickListener(this);
        card3 = findViewById(R.id.card3);
        card3.setOnClickListener(this);
        card4 = findViewById(R.id.card4);
        card4.setOnClickListener(this);
        card5 = findViewById(R.id.card5);
        card5.setOnClickListener(this);
        textoMusicaSelecionada = findViewById(R.id.textView);
        textoMusicaTocando = findViewById(R.id.textView2);

        imgPreview = findViewById(R.id.imageView);
        imgPreview.setOnClickListener(this);
        imgNext = findViewById(R.id.imageView3);
        imgNext.setOnClickListener(this);

        placarTempoAtual= findViewById(R.id.textView3);
        placarTempoRestante = findViewById(R.id.textView4);
    }
    public String formatarTempo(int tempo){
        int segundos = tempo/1000;
        int minutos = segundos/60;
        segundos = segundos%60;
        String tempoFormatado = String.format("%02d:%02d", minutos, segundos);
        return tempoFormatado;
    } ///convete os miliseguntos em segundos
    //___________________________________________________________________________________________________________________________

    ///trada dos elementos da toobar
    public  boolean onOptionsItemSelected(MenuItem item) {///todos os icones que estaop na tool  bar
        int id = item.getItemId();
        if(id == android.R.id.home) {
            finish();
        }    //____________________________Runnable__________________________________________________________________________________________

        if (id == R.id.id001){ ///se for o id 001 quer dizer que é para dar play
          play();

        }
        if (id == R.id.id003){
            stop();
        }
        if (id == R.id.id002){
            //pause
            if (mediaPlayer != null && mediaPlayer.isPlaying()){
                mediaPlayer.pause();{


    }
            }
        }
        return false;
    }
    //___________________________________________________________________________________________________________________________
    public boolean onCreateOptionsMenu(Menu menu) {///inflar o menu na tela 2, inpla na toobar os icones que vão aparecer. ingeta o menu dentro da toobar enquantos executa o codigo
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu, menu);
        return true;

    }
    //___________________________________________________________________________________________________________________________
    @Override
    public void onCompletion(MediaPlayer mediaPlayer) { ///chamado quando a musica termina
        handler.removeCallbacks(this); ///tira as chamadas que estavam agendadas
        mediaPlayer.release();
        mediaPlayer = null; ///limpa a memoria
        seekbar.setProgress(0); ///a bolinha volta para o inicio quando clicar em pare
        indiceLista++;
        if (indiceLista >= lista.size()){ //volta para o inicio da lista quando a ultima musica termina de tocar
            indiceLista = 0;
        }

        textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
        stop();
        play();

    }
    //___________________________SeekBar.OnSeekBarChangeListener__________________________________________________________________

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

    }
    //____________________________________________
    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }
    //____________________________________________

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) { ///metodo do controle da bolinha
        if (mediaPlayer!=null){///tira o dedo da seekbar
            mediaPlayer.seekTo((seekBar.getProgress()));
        }

    }
    //____________________________Runnable__________________________________________________________________________________________
    @Override
    public void run() {
        if (mediaPlayer!=null){
            int tempoAtual = mediaPlayer.getCurrentPosition();
            int duracao = mediaPlayer.getDuration();
            int tempoRestante = duracao - tempoAtual;
            placarTempoAtual.setText(formatarTempo(tempoAtual));
            placarTempoRestante.setText("-"+ formatarTempo(tempoRestante));

            seekbar.setProgress(mediaPlayer.getCurrentPosition());///precessa a seekbar de acordo a mediaplayer
            handler.postDelayed(this, 1000); ///a cada um segundo ele volta
        }

    }
    //____________________________View.OnClickListener______________________________________________________________________________

    @Override
    public void onClick(View view) { ///cada card ao ser clicado troca a musica
        if (view == card1){
            indiceLista = 0;
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
        }

        if (view == card2){
            indiceLista = 1;
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
        }

        if (view == card3){
            indiceLista = 2;
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
        }

        if (view == card4){
            indiceLista = 3;
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
        }

        if (view == card5){
            indiceLista = 4;
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
        }
        if (view == imgPreview){
            indiceLista --;
            if (indiceLista <0){
                indiceLista = lista.size()-1;

            }
            textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
            stop();
            play();
        }
        if (view == imgNext){
            indiceLista++;
            if (indiceLista >= lista.size()){
                indiceLista=0;
            }
        }
        textoMusicaSelecionada.setText("musica Selecionada:"+lista.get(indiceLista).getNome());
        stop();
        play();

    }
    public void play(){
        if (mediaPlayer == null) {///cria a musica
            mediaPlayer = MediaPlayer.create(this, lista.get(indiceLista).getMusica());
           /// textoMusicaTocando.setText("Musica Tocando:" + lista.get(indiceLista).getNome());
            toolbar.setTitle(lista.get(indiceLista).getNome());
            int x = indiceLista;
            x++;

            toolbar.setSubtitle(Integer.toString(x)+" de " +Integer.toString(lista.size()));
            mediaPlayer.setOnCompletionListener(this); ///metoda da musica
            seekbar.setMax(mediaPlayer.getDuration());
            handler.post(this);
            mediaPlayer.start();
        }else if (!mediaPlayer.isPlaying()){///se o mediaPlayer NÃO estiver tocando
            mediaPlayer.start();
            handler.post(this);
                    ///handler=
        }
    }
    public void stop(){
        if (mediaPlayer != null){///verifica se esta nulo
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;

        }
    }

}

