
package entrega;

import javax.swing.JOptionPane;

/*
Crie uma classe chamada ContaBancaria com os atributos titular, saldo e numeroConta. 

Adicione os métodos depositar(double valor), sacar(double valor) e exibirSaldo(). 
Crie uma classe ContaBancariaTest, instancie um objeto dessa classe, realize depósitos, saques e exiba o saldo.

 */
public class EntregaContaBancaria 
{
    private String titular;
    private double saldo;
    private int numeroConta;
    
    public EntregaContaBancaria(String titular, double saldo, int numeroConta)
    {
       this.titular = titular;
       this.saldo = saldo;
       this. numeroConta = numeroConta;
    }
    
    
    public boolean depositar(double valor)
    {
        if (valor > 0)
        {
        saldo = saldo + valor;
        return true;
        } else
        {
            return false;
        }
       
    }
    
    public boolean sacar(double valor)
    {
        if (valor > 0 && valor <= saldo)
        {
            saldo = saldo - valor;
            return true;
        } else
        {
            return false;
        }
    }
    
    public void exibirSaldo()
    {
        JOptionPane.showConfirmDialog(null, 
                String.format("Cliente: %s\nSaldo da conta: %.2f", this.titular, this.saldo));
    }
            
    
}
