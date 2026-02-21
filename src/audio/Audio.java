package audio;

public class Audio {
    private String titulo;
    private int duracaoEmSeg;
    private int totalDeReproducoes;
    private int curtidas;
    private double totalClassificacoes;
    private int numClassificacoes;

    public void reproduzir(){
        totalDeReproducoes++;
    }

    public void avaliar (double classificacao) {
        this.totalClassificacoes += classificacao;
        this.numClassificacoes++;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracaoEmSeg() {
        return duracaoEmSeg;
    }

    public void setDuracaoEmSeg(int duracaoEmSeg) {
        this.duracaoEmSeg = duracaoEmSeg;
    }

    public int getTotalDeReproducoes() {
        return totalDeReproducoes;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void curtir() {
        curtidas++;
    }

    public double getTotalClassificacoes() {
        return totalClassificacoes;
    }


    public int getNumClassificacoes() {
        return numClassificacoes;
    }

    @Override
    public String toString() {
        return "Audio{" +
                "titulo='" + titulo + '\'' +
                ", duracaoEmSeg=" + duracaoEmSeg +
                ", totalDeReproducoes=" + totalDeReproducoes +
                ", curtidas=" + curtidas +
                ", totalClassificacoes=" + totalClassificacoes +
                ", numClassificacoes=" + numClassificacoes +
                '}';
    }
}
