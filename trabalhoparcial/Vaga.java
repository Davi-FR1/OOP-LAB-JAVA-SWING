package trabalhoparcial;

import java.util.List;


public abstract class Vaga 
{
   private double valorBase;
   private String placa;
   private List<String> servicos;
    
    public Vaga()
    {
  
    }
    
    public Vaga(double valorBase)
    {
        this.valorBase = valorBase;
    }

    public Vaga(double valorBase, String placa, List<String> servicos) 
    {
        this.valorBase = valorBase;
        this.placa = placa;
        this.servicos = servicos;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    } 

    public String getPlaca() 
    {
        return placa;
    }

    public void setPlaca(String placa) 
    {
        this.placa = placa;
    }
    
    public List<String> getServicos() {
        return servicos;
    }

    public void setServicos(List<String> servicos) {
        this.servicos = servicos;
    }
    
    public double calcularServicos() {
        double total = 0;

        for (String s : servicos) {
            switch (s) {
                case "Lavagem":
                    total += 15;
                    break;
                case "Cera":
                    total += 10;
                    break;
                case "Óleo":
                    total += 30;
                    break;
            }
        }
        return total;
    }
    public abstract double calcularValor();
    
    
}
