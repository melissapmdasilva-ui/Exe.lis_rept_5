package lista.exer_while5;

import javax.swing.JOptionPane;

public class exer_while5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int par=0;
		int impar=0;
		int pos=0;
		int neg=0;
		int contador=0;
		int n1;
		
		String r;
		
		do {
			n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número"));
			contador ++;
			 
			if (n1%2==0) {
				par++;
			}
			else {
				impar++;
				}
			if (n1>0) {
				pos++;
			}
			else {
				neg++;
			}
			
			r = (JOptionPane.showInputDialog("Deseja encerrar o programa? Digite S para sim"));
			
		}
		
		while (!r.equalsIgnoreCase("S")); {
			JOptionPane.showMessageDialog(null, "Arrasou, sistema encerrado com sucesso");
			JOptionPane.showMessageDialog(null, "Os números par são " +par);
			JOptionPane.showMessageDialog(null, "Os números impar são " +impar);
			JOptionPane.showMessageDialog(null, "Os números positivo são  " +pos);
			JOptionPane.showMessageDialog(null, "Os números negativon são " +neg);
			 
			 
		}
	}

}
