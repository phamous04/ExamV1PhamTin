import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

public class Dessin_Animation extends JPanel implements Runnable{
	
	private final double TAILLE = 50;
	private final double DEPLACEMENT = 7.2;
	private final long TEMPS_SLEEP = 45;
	
	private boolean enCoursDAnimation = false;
	

	/**
	 * Create the panel.
	 */
	public Dessin_Animation() {

	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.drawLine(, , , );;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

}
