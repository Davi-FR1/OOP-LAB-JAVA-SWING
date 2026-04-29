
package entrega;


public class EntregaContaBancariaTest 
{
    
    public static void main(String[] args) 
    {
        
        EntregaContaBancaria c1 = new EntregaContaBancaria(
                                        "José Nivaldo", 150.57, 00001);
        c1.exibirSaldo();
        c1.depositar(500);
        c1.depositar(80);
        c1.exibirSaldo();
        c1.sacar(600);
        c1.exibirSaldo();
        
    }
    
}
