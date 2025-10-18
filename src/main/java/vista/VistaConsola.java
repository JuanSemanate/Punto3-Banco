package vista;

import java.util.Scanner;

public class VistaConsola {
    private final Scanner sc = new Scanner(System.in);

    public String pedirTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }
    public double pedirDouble(String msg) {
        while(true){
            try{
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().trim());
            }catch(Exception e){ System.out.println("Valor inválido."); }
        }
    }
    public int pedirEntero(String msg) {
        while(true){
            try{
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            }catch(Exception e){ System.out.println("Valor inválido."); }
        }
    }
    public void mostrar(String msg){ System.out.println(msg); }
}
