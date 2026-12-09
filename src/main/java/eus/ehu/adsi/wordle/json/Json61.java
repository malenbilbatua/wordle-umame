package eus.ehu.adsi.wordle.json;

public class Json61 {
    private int idPartida;
    private int saiakeraKop;
    private int denbora;
    private boolean asmatuta;

    public Json61() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json61(int idPartida, int saiakeraKop, int denbora, boolean asmatuta) {
        this.idPartida = idPartida;
        this.saiakeraKop = saiakeraKop;
        this.denbora = denbora;
        this.asmatuta = asmatuta;
    }

    public int getIdPartida() { return idPartida; }
    public void setIdPartida(int idPartida) { this.idPartida = idPartida; }
    
    public int getSaiakeraKop() { return saiakeraKop; }
    public void setSaiakeraKop(int saiakeraKop) { this.saiakeraKop = saiakeraKop; }
   
    public int getDenbora() { return denbora; }
    public void setDenbora(int denbora) { this.denbora = denbora; }
   
    public boolean isAsmatuta() { return asmatuta; }
    public void setAsmatuta(boolean asmatuta) { this.asmatuta = asmatuta; }
}
