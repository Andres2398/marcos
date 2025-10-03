package marco;


import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class LaminaInicial {
	public static void main(String[] args) {
		MarcoInicial miMarcoLamina = new MarcoInicial();

		LaminaIni miLamina = new LaminaIni();
		miMarcoLamina.add(miLamina);

	}
	//CERRAR MAIN
}

class MarcoInicial extends JFrame {

	public MarcoInicial() {
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		// setSize(500,500);
		setTitle("Ventana");
		// establecer el lugat y el tamaño de la pantalla
		setBounds(450, 450, 500, 500);

	}

}

class LaminaIni extends JPanel {
	//paintComponent cuidao con el nombre de la clase
	public void paintComponent(Graphics g) {
		g.drawString("Hola este es mi texto", 100, 100);

		g.drawRect(30, 30, 100, 50);
		
		g.fill3DRect(40, 40, 20, 20, true);

	}

}
