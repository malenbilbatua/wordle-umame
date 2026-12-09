package eus.ehu.adsi.wordle;

import java.util.List;

import eus.ehu.adsi.wordle.json.Json21;
import eus.ehu.adsi.wordle.json.Json61;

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
        // TODO
        return -1;
    }

    public Json61 partidakoInfoLortu(int idPartida){
        // TODO
        return null;
    }

    public void hasieratuEgunekoHitzaPartida(String gaurkoHitza){
        // TODO: Partida-k ez du (String, Json21) eraikitzailerik ezta hasieratuEgunekoHitzaPartida() metodorik
        // new Partida(gaurkoHitza, new Json21()).hasieratuEgunekoHitzaPartida();
    }

    public void hasieratuErronkaPartida(String hitza) {

    }

    public void ezabatuPartida(int idPartida){

    }
}