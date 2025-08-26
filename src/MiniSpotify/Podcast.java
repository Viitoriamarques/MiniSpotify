package MiniSpotify;


public  class Podcast extends Midia {
    private String apresentador;
    private int numeroEpisodio;


    public Podcast(String titulo, int duracao, String artista, String genero, String apresentador, int numeroEpisodio) {
        super(titulo, duracao, genero, artista);
        this.apresentador = apresentador;
        this.numeroEpisodio = numeroEpisodio;

    }

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }
    public void exibirDetalhes(){
        System.out.println("Podcast: " + getTitulo());
        System.out.println("Duração: "+ getDuracao());
        System.out.println("Formato: " + getArtista());
        System.out.println("Gênero: "+ getGenero());
        System.out.println("Apresentador: " + getApresentador());
        System.out.println("Episódio n°: "+ getNumeroEpisodio());


    }
}



