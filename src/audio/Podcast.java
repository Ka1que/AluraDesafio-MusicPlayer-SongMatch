package audio;

public class Podcast extends Audio implements Reproduzivel{
    private String nomeConvidado;
    private String[] podcaster;
    private String tema;// ao que será mais voltada as perguntas (biografia, trabalho, musica, jogos)

    public String getNomeConvidado() {
        return nomeConvidado;
    }

    public void setNomeConvidado(String nomeConvidado) {
        this.nomeConvidado = nomeConvidado;
    }

    public String[] getPodcaster() {
        return podcaster;
    }

    public void setPodcaster(String[] podcaster) {
        this.podcaster = podcaster;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
}
