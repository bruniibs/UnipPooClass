package com.mycompany.calculadoraa.modelo;

public class Validacao
{
    public Double n1 = 0.0;
    public Double n2 = 0.0;
    
    public String validar(String num1, String num2, String op)
    {
        String mensagem = "";
        try
        {
            n1 = Double.valueOf(num1);
            n2 = Double.valueOf(num2);
        }
        catch (Exception e)
        {
            mensagem = "Erro de conversão";
        }
        return mensagem;
    }
    
}
