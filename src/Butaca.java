package ProyectoAppGestoraCine.src;
public class Butaca {
//Atributos que tendra nuestra clase butaca
    private int fila;
    private int columna;
    private boolean ocupado;
    private boolean butacaVip;
//ConstructorParametrizado
    public Butaca (int fila, int columna, boolean ocupado, boolean butacaVip){
        this.fila=fila;
        this.columna=columna;
        this.ocupado=ocupado;
        this.butacaVip=butacaVip;
    }
//Metodos
    //Comprueba si esta ocupado una posicion
    public boolean estaOcupado() {
    return this.ocupado;
    }
    //Nos permitira asignar y vender la posicion de la butaca que indiquemos
    public void vender(){
        this.ocupado=true;
    }
    //Nos permitira eliminar la asignacion de una posicion de una butaca que indiquemos
    public void desocupar() {
        this.ocupado=false;
    }
    //Nos permitir saber si la posicion que indiquemos pertenece a los asientos vip o no
    public boolean esVip() {
        return this.butacaVip;
    }
//getters y setters
    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
    public boolean isOcupado() {
        return ocupado;
    }
    public boolean isButacaVip() {
        return butacaVip;
    }
    public void setFila(int fila) {
        this.fila = fila;
    }
    public void setColumna(int columna) {
        this.columna = columna;
    }
    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }
    public void setButacaVip(boolean butacaVip) {
        this.butacaVip = butacaVip;
    }
}
