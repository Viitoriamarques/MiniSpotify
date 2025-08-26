package MiniSpotify;

public  class AudioBook extends Midia {
  private String formato;

    public AudioBook(String titulo, int duracao, String genero, String artista) {
        super(titulo, duracao, genero, artista);
        this.formato = formato;
    }
    public String getFormato(){
        return formato;
    }
    public void setFormato (String formato){
        this.formato = formato;
    }
    public String infoAudio(){
        return "Audiobook: " + getTitulo()+ "| Artista: "+ getArtista()+"Duração: "+
                getDuracao()+ "min" + "Gênero: " + getGenero() +"|Formato: "+formato;
        }

        @Override
        public void exibirDetalhes() {
            System.out.println("Audiobook: " + getTitulo() + " | Artista: " + getArtista() + " | Duração: " + getDuracao() + " min | Gênero: " + getGenero() + " | Formato: " + formato);
        }


    }





