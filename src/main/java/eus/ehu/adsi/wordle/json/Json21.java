package eus.ehu.adsi.wordle.json;

public class Json21 {
    private int luzeraMax;
    private int saiakeraKop;
    private Integer denboraMuga; // null = denbora mugarik gabe

    // 1. Constructor vacío (Necesario para las librerías JSON)
    public Json21() {}

    // 2. Constructor con parámetros (Para crearlo fácil en tu código)
    public Json21(int luzeraMax, int saiakeraKop, Integer denboraMuga) {
        this.luzeraMax = luzeraMax;
        this.saiakeraKop = saiakeraKop;
        this.denboraMuga = denboraMuga;
    }

    // 3. Getters y Setters
    public int getLuzeraMax() { return luzeraMax; }
    public void setLuzeraMax(int luzeraMax) { this.luzeraMax = luzeraMax; }

    public int getSaiakeraKop() { return saiakeraKop; }
    public void setSaiakeraKop(int saiakeraKop) { this.saiakeraKop = saiakeraKop; }

    public Integer getDenboraMuga() { return denboraMuga; }
    public void setDenboraMuga(Integer denboraMuga) { this.denboraMuga = denboraMuga; }

    // 4. toString() (Para ver el contenido fácilmente en consola)
    @Override
    public String toString() {
        return "Json21{" +
                "luzeraMax=" + luzeraMax +
                ", saiakeraKop=" + saiakeraKop +
                ", denboraMuga=" + denboraMuga +
                '}';
    }
}
