package marco;

import java.awt.Dimension;
import java.awt.Image;

import java.awt.Toolkit;


import javax.swing.JFrame;


public class Marco {

	public static void main(String[] args) {
		
		
		MarcoCent miMarco = new MarcoCent();
		
	}
}


	/**
	 * clases dentro de otras clases no se pueden poner public
	 */



	 class MarcoCent extends JFrame {

		public MarcoCent() {
			setVisible(true);
			setDefaultCloseOperation(EXIT_ON_CLOSE);
			//setSize(500,500);
			
			//establecer el lugat y el tamaño de la pantalla
			setBounds(450,450,500,500);
			//conseguir toos los datos de la pantalla
			Toolkit miPantalla = Toolkit.getDefaultToolkit();
			//tomar dimensiones de la pantalla
			Dimension tamanoPantalla = miPantalla.getScreenSize();
			System.out.println(tamanoPantalla.width);
			System.out.println(tamanoPantalla.height);
			
			
		
			// establecer el icono de la imagen
			Image icono=miPantalla.getImage("icono.png");
			setIconImage(icono);
			
			
			
			
			
		}
		
		
	}


