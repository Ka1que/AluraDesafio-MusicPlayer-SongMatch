import audio.Musica;

public class Main {
    public static void main(String[] args) {

        Musica woc = new Musica();

        woc.setTitulo("Wind of Change");
        woc.setAlbum("Crazy World");
        woc.setGeneroMusical("rock");
        woc.setTemClipe(true);
        woc.setDuracaoEmSeg(274);
        woc.setBanda("Scorpions");
        woc.avaliar(7.4);

        System.out.println(woc.toString());
    }
}
