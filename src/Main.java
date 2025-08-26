import MiniSpotify.AudioBook;
import MiniSpotify.Midia;
import MiniSpotify.Musica;
import MiniSpotify.Podcast;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Midia> catalogo = new ArrayList<>();
        catalogo.add(new Musica("I want it That Way", "Backstreet Boy", 180, "POP"));
        catalogo.add(new Musica("Viagem", "Roupa Nova", 180, "MPB"));

        catalogo.add(new Podcast("Flow Podcast #100", 7200, "Entrevista", "Flow", "Igor", 100));
        catalogo.add(new Podcast("Café com Java", 1800, "Tecnologia", "DevTalks", "João", 42));

        catalogo.add(new AudioBook("Dom Quixote", 14400, "romance", "Miguel de Cervantes"));
        catalogo.add(new AudioBook("Clean Code", 21600, "Programação", "Robert C.Martin"));

        System.out.println("=====Catálogo Geral de Mídias====");
        for (Midia midia : catalogo) {
            System.out.println(midia);
        }
    }
}

