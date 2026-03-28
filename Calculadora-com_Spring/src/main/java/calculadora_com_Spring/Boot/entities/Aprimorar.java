package calculadora_com_Spring.Boot.entities;

public class Aprimorar {
    
    private String numeros;
    private String operacao;
    private double resultado;
    
    public Aprimorar(String numeros,String operacao, double resultado) {
        this.numeros = numeros;
        this.operacao = operacao;
        this.resultado = resultado;
    }

    public String getOperacao() {
        return operacao;
    }

    public double getResultado() {
        return resultado;
    }

    public String getNumeros() {
        return numeros;
    }

 
    
    
    
    

}
