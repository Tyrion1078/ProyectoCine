package ProyectoAppGestoraCine.src;
import java.util.Scanner;
public class AppCine {
    public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    Sala sala1=new Sala(1, 10, 15);
    sala1.estadoSala();
    scanner.close();   
    }
    
}


