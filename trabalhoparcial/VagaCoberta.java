package trabalhoparcial;


public class VagaCoberta extends Vaga 
{
    
    private double valor = 30.00;
    
    public double calcularValor(VagaComum v)
    {
       valor+= v.calcularServicos();
       return valor;      
    }

    @Override
    public double calcularValor() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    


    
}
