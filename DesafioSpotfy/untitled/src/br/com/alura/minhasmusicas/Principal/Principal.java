package br.com.alura.minhasmusicas.Principal;

import br.com.alura.minhasmusicas.modelos.MinhasPreferidas;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {

        Musica minhaMusica = new Musica();

        minhaMusica.setTitulo("Opera de meias");
        minhaMusica.setCantor("VMZ");

        for (int i = 0; i < 1000; i++){
            minhaMusica.reproduz();

        }

        for (int i = 0; i < 5; i++){
            minhaMusica.curte();
        }

        Podcast meuPodcast = new Podcast();

        meuPodcast.setTitulo(" Teoria da Conspiração de Bill Chipher ");
        meuPodcast.setApresentador(" 'Dipper' M.Pinnes.");

        for (int i = 0; i < 5000; i++) {
            meuPodcast.reproduz();

        }

        for (int i = 0; i < 1000; i++) {
            meuPodcast.curte();

        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhaMusica);



    }
}
