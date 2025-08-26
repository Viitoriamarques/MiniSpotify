package MiniSpotify;

public class Musica extends Midia{
    public Musica(String titulo, String artista, int duracao, String genero){
        super (titulo, duracao, genero,artista);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Música: "+ getTitulo());
        System.out.println("Artista: "+ getArtista());
        System.out.println("Duração: "+ getDuracao());
        System.out.println("Gênero: "+ getGenero());

    }
}
