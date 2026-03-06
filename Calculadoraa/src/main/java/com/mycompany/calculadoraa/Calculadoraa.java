/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoraa;

import com.mycompany.calculadoraa.apresentacao.frmPrincipal;

/**
 *
 * @author boo
 */
public class Calculadoraa {

    public static void main(String[] args)
    {
        Calculos calculos = new Calculos();
        
        Double resposta = calculos.calcular(4.0, 8.1, "+");
        
        System.out.println(resposta);
    }
}
