package com.mycompany.calculadoraa.modelo;

public class Controle
{
    
    public String executar(String num1, String num2, String op)
    {
        String mensagem = "";
        Double resultado = 0.0;
        Validacao validacao = new Validacao();
        mensagem = validacao.validar(num1, num2, op);
        if (mensagem.equals(""))
        {
            Calculos calculos = new Calculos();
            resultado = calculos.calcular(validacao.n1, validacao.n2, op);
            mensagem = resultado.toString();
        }
        return mensagem;
        
    }
    
}
