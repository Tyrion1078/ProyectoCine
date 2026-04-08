package ProyectoAppGestoraCine.src;
public class Sala {
//Atributos que tendra nuestra clase Sala
    private int numSala;
    private int numFilas;
    private int numColumnas;
    private Butaca[][] butacas;
//ConstructorParametrizado
    public Sala (int numSala, int numFilas, int numColumnas ){
        this.numSala=numSala;
        this.numFilas=numFilas;
        this.numColumnas=numColumnas;
        this.butacas=new Butaca[numFilas][numColumnas];
        //Indicamos una posicion a cada butaca dentro de la matriz
        for(int i=0;i<numFilas;i++){
            for(int j=0;j<numColumnas;j++){
                this.butacas[i][j]=new Butaca(i, j, false, false);
            }
        }
    }
//Metodos
    //Nos permitira consultar el estado de la sala mostrandonos los asientos ocupados y los quen no
    public void estadoSala() {
        for(int a=0;a<numColumnas;a++){
            System.out.print("C_"+a);
        }
            System.out.println();
         for(int b=0;b<numFilas;b++){
            System.out.print("F_"+b);
            for(int c=0;c<numColumnas;c++){
               if (butacas[b][c].estaOcupado()==false) {
                System.out.print("[_]");
               }else{System.out.print("[x]");}
            }
                System.out.println();
        }
    }
    //Nos permitira ubicar la venta dentro de la sala
    public boolean ubicacionVenta(int fila, int columna) {
        return false;
    }
//getters y setters
    public int getNumSala() {
        return numSala;
    }
    public int getNumFilas() {
        return numFilas;
    }
    public int getNumColumnas() {
        return numColumnas;
    }
    public Butaca[][] getButacas() {
        return butacas;
    }
    public void setNumSala(int numSala) {
        this.numSala = numSala;
    }
    public void setNumFilas(int numFilas) {
        this.numFilas = numFilas;
    }
    public void setNumColumnas(int numColumnas) {
        this.numColumnas = numColumnas;
    }
    public void setButacas(Butaca[][] butacas) {
        this.butacas = butacas;
    }
}
