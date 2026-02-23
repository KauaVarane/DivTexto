package View;

import javax.swing.JOptionPane;

import Controller.opController;

public class Principal {

	public static void main(String[] args) {
		opController op = new opController();
		String frase = JOptionPane.showInputDialog(null,"Digite uma frase : ");
		op.DivididePalavras(frase);
	}

}
