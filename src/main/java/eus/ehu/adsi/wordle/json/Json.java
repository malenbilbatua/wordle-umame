package eus.ehu.adsi.wordle.json;

public class Json { // JSON0 (el json que todos usaremos)
    private int erabId;
    private int partidaId;

    public Json() {}
        // Constructor vacío necesario para las librería

    public Json(int erabId, int partidaId) {
        this.erabId = erabId;
        this.partidaId = partidaId;
    }

    public int getErabId() { return erabId;}
    public void setErabId(int erabId) { this.erabId = erabId; }

    public int getPartidaId() { return partidaId;}
    public void setPartidaId(int partidaId) { this.partidaId = partidaId; }
}
