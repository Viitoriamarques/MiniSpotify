package MiniSpotify;

public abstract class Midia {
    private String titulo;
    private String artista;
    private int duracao;
    private String genero;


    public Midia(String titulo, int duracao, String genero, String artista) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.genero = genero;
        this.artista= artista;
    }

    public String getTitulo() {
        return titulo;

    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;

    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracaoSegundos) {
        this.duracao = duracaoSegundos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }


    public abstract void exibirDetalhes();

}
