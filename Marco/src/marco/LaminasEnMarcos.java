package marco;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.geom.Dimension2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class LaminasEnMarcos {

	public static void main(String[] args) {
		Marco2D marcoLamina = new Marco2D();

		Lamina2D miLamina = new Lamina2D();
		marcoLamina.add(miLamina);
	}
}

class Marco2D extends JFrame {
	public Marco2D() {
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		// setSize(500,500);
		setTitle("Ventana");
		// establecer el lugat y el tamaño de la pantalla
		setBounds(450, 450, 500, 500);

	}

}

class Lamina2D extends JPanel {
	// paintComponent cuidao con el nombre de la clase
	public void paintComponent(Graphics g) {
		Graphics2D grafico2d = (Graphics2D) g;
		
		
		//Crear elipse a partir de un triangulo
		
		//Rectangle2D rectangulo = new Rectangle2D.Double(100, 100, 200, 150);

		//grafico2d.draw(rectangulo);
		
		Ellipse2D elipse = new Ellipse2D.Double();
		//elipse.setFrame(rectangulo);
		
		//establecer la elipse con valores directamente
		//Rectangle2D rectangulo = new Rectangle2D.Double(100, 100, 200, 150);
		elipse.setFrame(100, 100, 200, 150);
		grafico2d.draw(elipse);
		//grafico2d.draw(rectangulo);
		Rectangle2D rectangulo = elipse.getBounds2D();
		grafico2d.draw(rectangulo);
		
		
		
		
		
		
		//crear Elipse con los objetos Point2D y dimension2D
//		Point2D loc = new Point2D.Double();
//		Dimension2D size = new Dimension(100,100);
		

		//elipse.setFrame(loc, size);
		

//			g.drawString("Hola este es mi texto", 100, 100);
//
//			g.drawRect(30, 30, 100, 50);
//
//			g.fill3DRect(40, 40, 20, 20, true);

	}
}
