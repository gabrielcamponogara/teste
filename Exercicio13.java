/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license a
 */

package com.mycompany.exercicio13;

/**
 *
 * @author DR DAL
 */
import javax.swing.JOptionPane;
public class Exercicio13 {

    public static void main(String[] args) {
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));
        if( (numero % 2) == 0 ){
JOptionPane.showMessageDialog(null,"É múltiplo de 2 !");
} else {
            JOptionPane.showMessageDialog(null,"Não é múltiplo deste numero ");
        }

        
                
        System.out.println("Hello World!");
    }
}
