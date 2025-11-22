/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poop10;

/**
 *
 * @author Michel
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public Cuenta() {
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public void consultarSaldo(){
        System.out.println(getSaldo());
    }
    
    public void depositarSaldo(double monto){
        saldo = saldo + monto;
        System.out.println(saldo);
    }
    
    public void retirarSaldo(double monto) throws SaldoInsuficienteException{
        if (saldo < monto){
            throw new SaldoInsuficienteException();
        }
        else {
            saldo = saldo - monto;
            System.out.println(saldo);
        }
    }
}
