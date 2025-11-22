/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poop10;

/**
 *
 * @author Michel
 */
public class POOP10 {

    public static double dividir (double x, double y)throws ArithmeticException{
        return x/y;
    }
    public static void main(String[] args) {
        double a = 5;
        double b = 2;
        double c = a/b;
        
        System.out.println(c);
        int[] arreglo = new int [5];
        
        try{
            for (int i = 0; i < 10; i++) {
                arreglo[i] = i;
            }
        }
        catch(ArrayIndexOutOfBoundsException x){
            x.printStackTrace();
            //System.out.println("Error: indice fuera de rango");
        }
        
        for (int i = 0; i < 5; i++) {
            arreglo[i] = i;
        }
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
        
        double x = 5;
        double y = 0;
        
        double w = dividir(x,y);
        System.out.println(w);
        
        Cuenta cuenta1 = new Cuenta();
        try {
        cuenta1.depositarSaldo(1000);
        cuenta1.consultarSaldo();
        cuenta1.retirarSaldo(500);
        cuenta1.retirarSaldo(300);
        cuenta1.retirarSaldo(300);
        }
        catch (SaldoInsuficienteException e){
            e.printStackTrace();
        }
    }
    
}
