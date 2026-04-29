package trabalhoparcial;


public class VagaComum extends Vaga 
{
    private double valor = 20.00; 
    
    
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
