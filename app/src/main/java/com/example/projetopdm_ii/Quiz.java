package com.example.projetopdm_ii;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Quiz extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {
    private NavigationView navigationView;
    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;
    private RadioButton radioButton, radioButton1, radioButton2, radioButton3;
    private RadioGroup grupo;
    private TextView acertos, erros, perguntas, quantidade;
    private ArrayList <Perguntas> lista;
    private int indecelista;
    private Button verificar, proximo;
    private String resposta;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainquiz), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        verificar = findViewById(R.id.button4);
        verificar.setOnClickListener(this);
        proximo = findViewById(R.id.button3);
        proximo.setOnClickListener(this);

        acertos = findViewById(R.id.acertos);
        erros = findViewById(R.id.erros);
        perguntas = findViewById(R.id.perguntas);
        quantidade = findViewById(R.id.quant);

        grupo = findViewById(R.id.grupo);
        grupo.setOnCheckedChangeListener(this);

        radioButton=findViewById(R.id.radioButton);
        radioButton1=findViewById(R.id.radioButton2);
        radioButton2=findViewById(R.id.radioButton3);
        radioButton3=findViewById(R.id.radioButton4);

        drawerLayout = findViewById(R.id.mainquiz);

        navigationView=findViewById(R.id.idnavigationquiz);
        toolbar = findViewById(R.id.toolbar4);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                if (menuItem.getItemId() == R.id.idhome){
                    drawerLayout.close();
                    startActivity(new Intent(Quiz.this, TelaHome.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idTela02){
                    drawerLayout.close();
                    startActivity(new Intent(Quiz.this, Tela02.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idtela03){
                    drawerLayout.close();
                    startActivity(new Intent(Quiz.this, Tela03.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idquiz){
                    drawerLayout.close();
                    return true;
                }
                if (menuItem.getItemId() == R.id.idsobre){
                    drawerLayout.close();
                    startActivity(new Intent(Quiz.this, Quiz.class));

                    return true;
                }

                return false;
            }
        });
        lista = new ArrayList<Perguntas>();
        indecelista = 0;
        carregaperguntas();
    }
    public void carregaperguntas (){
        lista.add (new Perguntas ("Demon Slayer:\nComo se chamam os demonios de Demon Slayer?", "Oni", "Hashira", "Shira", "Demo", "oni"));
        lista.add (new Perguntas ("Demon Slayer:\nQuem é casal kanon de Demon Slayer?", "Taylor Swift e Bjordan", "Obanai e Shinobu", "Tanjiro e Nezuko", "Zenitsu e Nezuko", "Zenitsu e Nezuko"));
        lista.add (new Perguntas ("Demon Slayer:\nQual é o nome da técnica de respiração original da qual todas as outras respirações derivam?", "Respiração do Fogo", "Respiração da Lua", "Respiração do Sol", "Respiração da Agua", "Respiração do Sol"));
        lista.add (new Perguntas ("Demon Slayer:\nQual é o nome do ferreiro responsável por forjar as espadas Nichirin de Tanjiro Kamado?", "Kotetsu", "Hotaru Haganezuka", "Kozo Kanamori", "Tecchin Tecchikawahara", "Hotaru Haganezuka"));
        lista.add (new Perguntas ("Demon Slayer:\nQual Hashira utilizava a Respiração do Som antes de se aposentar?", "Sanemi Shinazugawa", "Obanai Iguro", "Kyojuro Rengoku", "Tengen Uzui", "Tengen Uzui"));
        lista.add (new Perguntas ("Demon Slayer:\n Qual forma da Respiração do Trovão é a única que Zenitsu Agatsuma consegue dominar inicialmente, aperfeiçoando-a ao extremo?", "Sétima Forma: Deus do Trovão Flamejante", "Segunda Forma: Bola de Trovão", "Quarta Forma: Trovão Distante", "Primeira Forma: Lampejo do Trovão", "Primeira Forma: Lampejo do Trovão"));
        //Mobile Legends
        lista.add (new Perguntas ("Mobile Legends:\n Qual feitiço de batalha é obrigatório para os jogadores que atuam na função de Caçador (Jungler), permitindo causar dano verdadeiro elevado a monstros e roubar objetivos?", "Inspirar", "Executar", "Caçar", "Chamas", "Caçar"));

        lista.add (new Perguntas ("Mobile Legends:\nQual item de defesa física possui uma passiva única que reflete parte do dano de ataques básicos de volta ao atacante e reduz sua velocidade de ataque?", "Armadura de Lâminas", "Imortalidade", "Escudo de Atena", "Couraça Antiga", "Armadura de Lâminas"));

        lista.add (new Perguntas ("Mobile Legends:\nNa história do Império Moniyan, quem é o irmão mais novo de Silvanna que foi corrompido pelo Abismo?", "Tigreal", "Dyrroth", "Alucard", "Granger", "Dyrroth"));

        lista.add (new Perguntas ("Mobile Legends:\nQual é o efeito do atributo 'Corta-Cura' presente em itens como Alabarda dos Mares, Varinha Brilhante e Domínio de Gelo?", "Reduz a regeneração de vida e os escudos recebidos pelo alvo", "Rouba o escudo do inimigo para o atacante", "Converte a cura inimiga em dano mágico", "Impede que o inimigo utilize feitiços de batalha", "Reduz a regeneração de vida e os escudos recebidos pelo alvo"));
        Collections.shuffle(lista);
        perguntas.setText(lista.get(indecelista).getPergunta());

        radioButton.setText(lista.get(indecelista).getOpcaoA());
        radioButton1.setText(lista.get(indecelista).getOpcaoB());
        radioButton2.setText(lista.get(indecelista).getOpcaoC());
        radioButton3.setText(lista.get(indecelista).getOpcaoD());

    }

    @Override
    public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
        if (i == radioButton.getId()) {
       resposta = radioButton.getText().toString();
        }
        if (i == radioButton1.getId()) {
            resposta = radioButton1.getText().toString();

        }
        if (i == radioButton2.getId()) {
            resposta = radioButton2.getText().toString();

        }
        if (i == radioButton3.getId()) {
            resposta = radioButton3.getText().toString();

        }

    }

    @Override
    public void onClick(View view) {
        if (view == verificar){
            if (resposta.compareToIgnoreCase(lista.get(indecelista).getGabarito())==0){
                int x = Integer.parseInt(acertos.getText().toString());
                x ++;
                acertos.setText(Integer.toString(x));
            }
            else {
                int y = Integer.parseInt(erros.getText().toString());
                y ++;
                acertos.setText(Integer.toString(y));
            }
        }
        if (view == proximo){

        }
    }
}