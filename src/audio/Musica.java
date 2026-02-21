package audio;

import java.util.Arrays;

public class Musica extends Audio implements Reproduzivel{
    private String generoMusical;
    private String banda;
    private boolean temClipe;
    private String[] participacoes;
    private String album;

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public String getBanda() {
        return banda;
    }

    public void setBanda(String banda) {
        this.banda = banda;
    }

    public boolean isTemClipe() {
        return temClipe;
    }

    public void setTemClipe(boolean temClipe) {
        this.temClipe = temClipe;
    }

    public String[] getParticipacoes() {
        return participacoes;
    }

    public void setParticipacoes(String[] participacoes) {
        this.participacoes = participacoes;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "generoMusical='" + generoMusical + '\'' +
                ", banda='" + banda + '\'' +
                ", temClipe=" + temClipe +
                ", participacoes=" + Arrays.toString(participacoes) +
                ", album='" + album + '\'' +
                ", titulo='" + getTitulo() + '\'' +
                ", duracaoEmSeg=" + getDuracaoEmSeg() +
                ", totalDeReproducoes=" + getTotalDeReproducoes() +
                ", curtidas=" + getCurtidas() +
                ", totalClassificacoes=" + getTotalClassificacoes() +
                ", numClassificacoes=" + getNumClassificacoes() +
                '}';
    }
}
