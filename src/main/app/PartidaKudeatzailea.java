public class PartidaKudeatzailea{
    // EMA: Singleton patroia erabiliko dugu klase hau sortzeko, hau da, klase honen instantzia bakarra egongo da beti.
    private static PartidaKudeatzailea nireEMAPartidaKud  = null;
    
    private PartidaKudeatzailea() {}
    
    public static PartidaKudeatzailea getEMAPartidaKud() {
        if(nireEMAPartidaKud == null) {
            nireEMAPartidaKud = new PartidaKudeatzailea();
        }
        return nireEMAPartidaKud;
    }
    
    // ATRIBUTUAK
    private List<Partida> partidaZerrenda;

    // METODOAK
    public int partidaSortu(String hitza, Json21 arauak) {
        
    }

    public Json61 partidakoInfoLortu(int idPartida){

    }

    public void hasieratuEgunekoHitzaPartida(String gaurkoHitza){
        new Partida(gaurkoHitza, new Json21()).hasieratuEgunekoHitzaPartida();
    }

    public void hasieratuErronkaPartida(String hitza) {

    }

    public void ezabatuPartida(int idPartida){

    }
}