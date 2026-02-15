// 1. Criar uma aplicação em Java que tenha uma função recursiva que calcule o somatório do N primeiros 
// número NATURAIS (a função deve retornar zero para números negativos). O Código deve apresentar, em formato de comentário, 
// como foi definida a condição de parada; O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos; 

package view;
import javax.swing.*;
import controller.metodos;
public class PRINCIPAL {

	public static void main(String[] args) {
		 
		    metodos m = new metodos();

	        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero natural:"));

	        int resultado = m.soma (numero);

	        System.out.println("Soma = " + resultado);
	
	}

}
