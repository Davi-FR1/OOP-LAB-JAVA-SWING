package Entrega;


public class Calculadora 
{
    private double peso;
    private double altura;
    
    public Calculadora()
    {
        this(0, 0);
    }
    
    public Calculadora(double peso, double altura)
    {
        this.peso = peso;
        this.altura = altura;
    }
    
    public void setPeso(double peso)
    {
        this.peso = peso;
    }
    public void setAltura(double altura)
    {
        this.altura = altura;
    }
    
    public double getPeso()
    {
        return this.peso;
    }
    
    public double getAltura()
    {
        return this.altura;
    }
    
    public double calcIMC()
    {
       return this.peso/(Math.pow(this.altura, 2));
    }
    
    
    @Override
    public String toString()
    {
        return String.format("Peso: %.2f\nAltura: %.2f\n", 
                                peso, altura);
    }
    
    
    
}
